package com.infrrd.fwk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.time.Duration;

public class CalendarUtils {
    private WebDriver driver;
    private WebDriverWait wait;

    public CalendarUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectDateNextMonth(int dayOfMonth) {
        LocalDate today = LocalDate.now();
        LocalDate nextMonth = today.plusMonths(1);
        String monthYear = nextMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + " " + nextMonth.getYear();

        // MakeMyTrip calendar: month headers have class 'DayPicker-Caption' or similar
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'DayPicker-Caption') or contains(@class,'dp-') or //h2]")));
        List<WebElement> headers = driver.findElements(By.xpath("//div[contains(@class,'DayPicker-Caption')] | //div[contains(@class,'monthName')] | //h2"));
        WebElement targetHeader = null;
        for (WebElement h : headers) {
            if (h.getText().contains(String.valueOf(nextMonth.getYear())) && h.getText().contains(nextMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH))) {
                targetHeader = h;
                break;
            }
        }

        if (targetHeader == null) {
            // try clicking next month arrow
            try {
                WebElement next = driver.findElement(By.xpath("//span[contains(@class,'DayPicker-NavButton') and contains(@aria-label,'Next')] | //span[contains(@class,'next')] | //button[contains(@aria-label,'Next')]"));
                next.click();
                Thread.sleep(500);
                headers = driver.findElements(By.xpath("//div[contains(@class,'DayPicker-Caption')] | //div[contains(@class,'monthName')] | //h2"));
                for (WebElement h : headers) {
                    if (h.getText().contains(String.valueOf(nextMonth.getYear())) && h.getText().contains(nextMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH))) {
                        targetHeader = h;
                        break;
                    }
                }
            } catch (Exception ignored) {}
        }

        if (targetHeader == null) {
            throw new RuntimeException("Could not find calendar panel for: " + monthYear);
        }

        WebElement parent = targetHeader.findElement(By.xpath("..")); // parent containing days
        WebElement dayCell = parent.findElement(By.xpath(".//div[normalize-space()='" + dayOfMonth + "'] | .//p[normalize-space()='" + dayOfMonth + "'] | .//td[normalize-space()='" + dayOfMonth + "']"));
        dayCell.click();
    }
}
