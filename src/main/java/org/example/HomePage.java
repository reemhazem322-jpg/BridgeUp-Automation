package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver browser;
    WebDriverWait mywait;

    public HomePage(WebDriver browser)
    {
        this.browser=browser;
        mywait=new WebDriverWait(browser, Duration.ofSeconds(5));
    }
    public final By CompanyLink = By.cssSelector("div>i.fa-building");

    public void ClickonCompanyLink()
    {
        mywait.until(ExpectedConditions.elementToBeClickable(CompanyLink)).click();
    }


}
