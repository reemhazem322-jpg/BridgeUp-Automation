import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver browser;
    WebDriverWait Mywait;


    public final By WelcomeMessage = By.xpath("//div[contains(@class,'absolute')]/h1[contains(@class,'leading-tight')]");
    public LoginPage(WebDriver browser)
    {
        this.browser=browser;
        Mywait=new WebDriverWait(browser, Duration.ofSeconds(11));
    }
    public String GetText()
    {
        System.out.println(browser.findElements(WelcomeMessage).size());
        return Mywait.until(ExpectedConditions.presenceOfElementLocated(WelcomeMessage)).getText();

    }
}
