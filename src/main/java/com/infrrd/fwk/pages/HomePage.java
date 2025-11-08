package com.infrrd.fwk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
    private WebDriverWait wait;

    // MakeMyTrip's flight inputs: using placeholders and aria-labels
    private By fromInput = By.id("fromCity");
    private By toInput = By.id("toCity");
    private By fromInputSearch = By.xpath("//input[@placeholder='From']");
    private By toInputSearch = By.xpath("//input[@placeholder='To']");
    private By departDateInput = By.xpath("//label[text()='Depart']/following::div[contains(@class,'fsw_inputBox')][1]");
    private By searchButton = By.xpath("//p[text()='Search']");

    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterSource(String src) {
        wait.until(ExpectedConditions.elementToBeClickable(fromInputSearch)).click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(fromInputSearch));
        input.clear();
        input.sendKeys(src);
        // wait and select first suggestion
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ENTER);
    }

    public void enterDestination(String dst) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(toInputSearch));
        input.clear();
        input.sendKeys(dst);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ENTER);
    }

    public void openDepartDate() {
        wait.until(ExpectedConditions.elementToBeClickable(departDateInput)).click();
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
