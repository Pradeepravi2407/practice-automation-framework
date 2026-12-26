package functionality;

import locators.CentralLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class FormFunctionality {

    private WebDriver driver; // WHY: functionality needs driver to act on browser

    // WHY constructor: test passes driver here, so same browser is used everywhere
    public FormFunctionality(WebDriver driver) {
        this.driver = driver;
    }

    // HOW: find element using central locator, type value with sendKeys
    public void fillForm(String fName, String lName, String emailId, String mobileNo) {
        driver.findElement(CentralLocators.firstName).sendKeys(fName);
        driver.findElement(CentralLocators.lastName).sendKeys(lName);
        driver.findElement(CentralLocators.email).sendKeys(emailId);
        driver.findElement(CentralLocators.genderMale).click();
        driver.findElement(CentralLocators.mobile).sendKeys(mobileNo);
    }

    public void submitForm() {
        WebElement btn = driver.findElement(CentralLocators.submitBtn);
        // WHY JS click: footer/ad intercepts normal click; JS clicks directly on element
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    // HOW: read popup text so test can assert/validate it
    public String getSuccessTitle() {
        return driver.findElement(CentralLocators.successTitle).getText();
    }
}