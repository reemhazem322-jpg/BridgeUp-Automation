import org.example.LandingPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Collection;
import java.util.Objects;

public class LandingPageTestCases extends BaseClass {
    LandingPage landingpage;
    SoftAssert MyAssert = new SoftAssert();

    @BeforeMethod
    public void PreconditionLandingpage() {
        landingpage = new LandingPage(Browser);

    }


    @Test
    public void ClickOnRegisterButton() {
        landingpage.ClickonRegisterButton();
        MyAssert.assertTrue(Objects.requireNonNull(Browser.getCurrentUrl()).contains("/register"));

    }
}

