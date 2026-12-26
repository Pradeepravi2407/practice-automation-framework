package locators;

import org.openqa.selenium.By; // HOW: By class tells Selenium HOW to find element (id/xpath/css)

public class CentralLocators {

    // ===== Registration Form Page =====
    // WHY By.id: id is unique and fastest locator; prefer id > name > css > xpath
    public static By firstName = By.id("firstName");
    public static By lastName  = By.id("lastName");
    public static By email     = By.id("userEmail");
    // WHY xpath with text: gender label has no id; we click label text "Male"
    public static By genderMale = By.xpath("//label[text()='Male']");
    public static By mobile    = By.id("userNumber");
    public static By submitBtn = By.id("submit");

    // ===== Success Popup =====
    // HOW: after submit, popup title appears; test validates this text
    public static By successTitle = By.id("example-modal-sizes-title-lg");
}