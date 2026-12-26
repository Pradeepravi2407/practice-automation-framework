package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import java.time.Duration;

public class BaseTest {

    
    public static WebDriver driver;

    // WHY @BeforeClass: runs ONCE before all tests in class -> launch browser once (my project flow)
    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver(); // HOW: Selenium Manager auto-downloads matching ChromeDriver
        driver.manage().window().maximize();
        // WHY implicit wait: Selenium waits up to 10s for element before failing
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // WHY @BeforeMethod: runs before EVERY test -> fresh page for each scenario
    @BeforeMethod
    public void openApplication() {
        driver.get(ConfigReader.get("url")); // HOW: URL from config, not hard-coded
    }

    // WHY @AfterClass: runs ONCE after all tests -> close browser once
    @AfterClass
    public void closeBrowser() {
        driver.quit(); // HOW: quit closes all windows + ends session (close = only current window)
    }
}