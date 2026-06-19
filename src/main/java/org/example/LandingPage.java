package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage {
    WebDriver browser;
    WebDriverWait MyWait;

    public LandingPage( WebDriver browser)
    {
        this.browser=browser;
        MyWait=new WebDriverWait(browser, Duration.ofSeconds(5));
    }
    public final By RegisterLink=By.cssSelector("button.border-violet-700");


    public void  ClickonRegisterButton()
    {
//        System.out.println(
//                browser.findElements(RegisterLink).size()
//        );
        MyWait.until(ExpectedConditions.visibilityOfElementLocated(RegisterLink)).click();


    }
}
