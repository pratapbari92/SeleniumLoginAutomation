import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {
    @Test
    public void openGoogle()
    {

        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Maximize browser window
        driver.manage().window().maximize();

        // Print page title
        System.out.println(driver.getTitle());

        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");



    }
}
