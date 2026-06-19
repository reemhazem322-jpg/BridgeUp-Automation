import org.example.HomePage;
import org.example.LandingPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Objects;

public class HomePageTestCases extends BaseClass{
HomePage homepage;
LandingPage landpage;
    SoftAssert MyAssert = new SoftAssert();

    @BeforeMethod
    public void PreconditionOfHomePage()
    {
        landpage=new LandingPage(Browser);
        landpage.ClickonRegisterButton();
        homepage=new HomePage(Browser);
    }
    @Test
    public void ClickOnCompanyLink()
    {
        homepage.ClickonCompanyLink();
        MyAssert.assertTrue(Objects.requireNonNull(Browser.getCurrentUrl()).contains("/registerCompany"));
    }
}
