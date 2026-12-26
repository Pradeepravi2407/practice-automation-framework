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
        // WHY headless: Jenkins has no desktop, config Y = browser without window
        org.openqa.selenium.chrome.ChromeOptions options =
                new org.openqa.selenium.chrome.ChromeOptions();
        if ("Y".equalsIgnoreCase(ConfigReader.get("headless"))) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-gpu");
        }
        driver = new ChromeDriver(options);
        if (!"Y".equalsIgnoreCase(ConfigReader.get("headless"))) {
            driver.manage().window().maximize();
        }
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