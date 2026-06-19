import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
WebDriver Browser;


@BeforeMethod
public void  SetUp()
{
    Browser=new ChromeDriver();
    Browser.get("http://localhost:5173/");
    Browser.manage().window().maximize();
}
}
