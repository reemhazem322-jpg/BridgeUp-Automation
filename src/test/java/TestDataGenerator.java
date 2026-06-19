import org.openqa.selenium.WebDriver;

public class TestDataGenerator extends BaseClass{
    public TestDataGenerator(WebDriver browser) {
        super();
    }

    public static String generateEmail() {
        return "reem" + System.currentTimeMillis() + "@gmail.com";
    }
}
