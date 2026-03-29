import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SauceDemoTest {

    @Test
    public void openBrowser() {

        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to the URL
        driver.get("https://www.saucedemo.com");

        // Print the page title
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        // Close the browser
        driver.quit();
    }
}