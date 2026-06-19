import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CompanyRegister {
    WebDriver MyBrowser;
    WebDriverWait MyWait;
public final By CompanyName =By.cssSelector("input[name='companyName']");
public final By BusinessEmail =By.cssSelector("input[placeholder='hr@company.com']");
public final By Password =By.cssSelector("input[name='password']");
public final By ConfirmPassword=By.cssSelector("input[name='confirmPassword']");
public final By ContactPhone =By.cssSelector("input[placeholder=\"+20 1000 000 000\"]");
public final By industry =By.cssSelector("input[placeholder='Software Company']");
public final By CompanyDescription=By.cssSelector("textarea[name='description']");
public final By CommercialCard =By.cssSelector("input[name='commercialRegister']");
public final By Taxcard=By.cssSelector("input[name=\"taxCard\"]");
public final By checkPolicy =By.xpath("//input[contains(@name,'Terms')]");
public final By SubmitButton =By.cssSelector("button[class*='bg-[#6D4AFF] ']");

public CompanyRegister(WebDriver MyBrowser)
{
this.MyBrowser=MyBrowser;
MyWait=new WebDriverWait(MyBrowser, Duration.ofSeconds(5));
}

public void EnterCompanyName(String companyname)
{
MyWait.until(ExpectedConditions.visibilityOfElementLocated(CompanyName)).sendKeys(companyname);
}

public void EnterBusinessEmail(String email)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(BusinessEmail)).sendKeys(email);
}

public void EnterPassword(String password)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(Password)).sendKeys(password);

}

public  void  EnterConfirmPassword(String confirmpassword)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(ConfirmPassword)).sendKeys(confirmpassword);
}

public void EnterContactPhone(String contactnumber)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(ContactPhone)).sendKeys(contactnumber);
}

public void EnterIndustry(String field)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(industry)).sendKeys(field);
}

public void EnterCompanyDescription(String Description)
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(CompanyDescription)).sendKeys(Description);
}

public void UploadCommercialCardFile(String commercialPath)
{

MyWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='commercialRegister']"))).sendKeys(commercialPath);
//    System.out.println(MyBrowser.findElements(CommercialCard).size());
}
public void UploadTaxCard(String TaxPath)
{
    MyWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name=\"taxCard\"]"))).sendKeys(TaxPath);
}
public void TickcheckPolicy()
{
    MyWait.until(ExpectedConditions.visibilityOfElementLocated(checkPolicy)).click();
}
public void ClickSubmitButton()
{
    MyWait.until(ExpectedConditions.elementToBeClickable(SubmitButton)).click();
}
}
