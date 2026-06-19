import org.example.HomePage;
import org.example.LandingPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.Browser;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Objects;

public class CompanyRegisterTestCase extends BaseClass {

    LandingPage LandyPage;
    HomePage Myhomepage;
    CompanyRegister register;
    LoginPage MyLogin;
    TestDataGenerator Datagenerate;
    SoftAssert MyAssert = new SoftAssert();

    @BeforeMethod
    public void CompanyRegisterPrecondition()
    {LandyPage =new LandingPage(Browser);
        LandyPage.ClickonRegisterButton();
        Myhomepage=new HomePage(Browser);
        Myhomepage.ClickonCompanyLink();


    }

    @DataProvider(name = "companyRegisterData")
    public Object[] [] GetData()
    {
        return new Object[][]{

                {"Carey and Bates Plc",Datagenerate.generateEmail(),"Rtt@12344","Rtt@12344","01115362846","Software","Quod est minus neces",
                "C:/Users/reemh/Desktop/test_files/TC01_report_valid_2mb.pdf","C:/Users/reemh/Desktop/test_files/TC01_report_valid_2mb.pdf",true},
                {"Mills and George Trading",Datagenerate.generateEmail(),"Uio@8908","Uio@8908","01123180418","Machine","Quod est minus neces",
                        "C:/Users/reemh/Desktop/test_files/TC01_report_valid_2mb.pdf","C:/Users/reemh/Desktop/test_files/TC01_report_valid_2mb.pdf",false
                }

        };
    }
@Test(dataProvider = "companyRegisterData")
    public void CheckRegisterwithMultipleDta(String companyname,String email,String password,String confirmpasword, String phone, String industry,String desc , String commcard , String taxcard, boolean isValid)

{
    register=new CompanyRegister(Browser);
    register.EnterCompanyName(companyname);
    register.EnterBusinessEmail(email);
    register.EnterPassword(password);
    register.EnterConfirmPassword(confirmpasword);
    register.EnterContactPhone(phone);
    register.EnterIndustry(industry);
    register.EnterCompanyDescription(desc);
    register.UploadCommercialCardFile(commcard);
    register.UploadTaxCard(taxcard);
    register.TickcheckPolicy();
    register.ClickSubmitButton();
MyLogin=new LoginPage(Browser);
if(isValid)
{
    MyAssert.assertEquals(MyLogin.GetText(),"Welcome Back");
}
   else{
    MyAssert.assertTrue(Objects.requireNonNull(Browser.getCurrentUrl()).contains("/registerCompany"));
   }
}
}
