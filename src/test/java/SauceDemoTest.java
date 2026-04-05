import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SauceDemoTest {
	private final String url = "https://www.saucedemo.com";
    @Test
    public void openBrowser() {

        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to the URL
        driver.get(url);

        // Print the page title
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        // Close the browser
        driver.quit();
    }
}