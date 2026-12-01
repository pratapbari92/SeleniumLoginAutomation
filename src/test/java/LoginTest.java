import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import java.time.Duration;


public class LoginTest {
    @Test
    public void openGoogle()
    {

        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Google website
        driver.get("https://www.google.com");

        // Maximize browser window
        driver.manage().window().maximize();

        // Print page title
        System.out.println(driver.getTitle());


        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");


        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client");
        //put username &password and click on login button
        driver.findElement(By.cssSelector("input[id='userEmail']")).sendKeys("pratapbari0209@gmail.com");
        driver.findElement(By.cssSelector("input[id='userPassword']")).sendKeys("Pratap@123");
        driver.findElement(By.cssSelector("input[id='login']")).click();
        //clicking on signout button
        driver.findElement(By.xpath("(//button[normalize-space()='Sign Out'])[1]")).click();







    }
}
