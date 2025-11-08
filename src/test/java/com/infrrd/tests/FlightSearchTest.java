package com.infrrd.tests;

import com.infrrd.fwk.driver.DriverFactory;
import com.infrrd.fwk.pages.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class FlightSearchTest {
    private WebDriver driver;
    private final String baseUrl = "https://www.makemytrip.com/flights";

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get(baseUrl);
    }

    @Test
    public void searchFlights_and_printTwoCheapest_and_openGoogleInNewTab() throws Exception {
        HomePage home = new HomePage(driver);

        // sample source and destination
        home.enterSource("Bengaluru");
        home.enterDestination("Mumbai");

        // open calendar and select day 10 of next month
        home.openDepartDate();
        CalendarUtils cal = new CalendarUtils(driver);
        cal.selectDateNextMonth(10);

        home.clickSearch();

        ResultsPage results = new ResultsPage(driver);
        List<ResultsPage.FlightInfo> flights = results.getFlightsWithPrices();

        if (flights.size() < 2) {
            System.out.println("Less than 2 flights found. Found: " + flights.size());
        } else {
            System.out.println("Cheapest: " + flights.get(0));
            System.out.println("Second cheapest: " + flights.get(1));
        }

        // Additional scenario: open new tab, navigate to Google, validate title
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
        java.util.List<String> tabs = new java.util.ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        driver.get("https://www.google.com");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("google"));

        // take a screenshot of the results page (saved in project root)
        driver.switchTo().window(tabs.get(0));
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("makemytrip_results_screenshot.png");
        Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Saved screenshot: " + dest.getAbsolutePath());

        // close google tab and switch back
        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
