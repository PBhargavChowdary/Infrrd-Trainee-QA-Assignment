package com.infrrd.fwk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ResultsPage extends BasePage {
    private By flightRows = By.xpath("//div[contains(@class,'fli-list') or contains(@class,'result')]");

    public ResultsPage(WebDriver driver) {
        super(driver);
    }

    public List<FlightInfo> getFlightsWithPrices() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(flightRows));
        List<WebElement> rows = driver.findElements(flightRows);
        List<FlightInfo> flights = new ArrayList<>();
        for (WebElement r : rows) {
            try {
                WebElement priceEl = r.findElement(By.xpath(".//div[contains(@class,'price') or contains(@class,'fli-price') or .//span[contains(text(),'₹')]] | .//span[contains(text(),'₹')]"));
                String priceText = priceEl.getText();
                int price = parsePrice(priceText);
                String airline = "";
                try {
                    airline = r.findElement(By.xpath(".//span[contains(@class,'airline') or contains(@class,'airlineName')]")).getText();
                } catch (Exception ignored) {}
                flights.add(new FlightInfo(airline, price, r));
            } catch (Exception ignored) {}
        }
        return flights.stream().sorted(Comparator.comparingInt(f -> f.price)).collect(Collectors.toList());
    }

    private int parsePrice(String text) {
        String digits = text.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return Integer.MAX_VALUE;
        return Integer.parseInt(digits);
    }

    public static class FlightInfo {
        public String airline;
        public int price;
        public WebElement sourceRow;
        public FlightInfo(String airline, int price, WebElement sourceRow) {
            this.airline = airline;
            this.price = price;
            this.sourceRow = sourceRow;
        }
        @Override
        public String toString() {
            return "FlightInfo{" + "airline='" + airline + '\'' + ", price=" + price + '}'; 
        }
    }
}
