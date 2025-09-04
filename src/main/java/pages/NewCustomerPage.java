package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewCustomerPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='New Customer']")
    private WebElement newCustomerLink;

    @FindBy(name = "name")
    private WebElement customerNameInput;

    @FindBy(xpath = "(//input[@name='rad1'])[1]")
    private WebElement maleRadio;

    @FindBy(xpath = "(//input[@name='rad1'])[2]")
    private WebElement femaleRadio;

    @FindBy(id = "dob")
    private WebElement dobInput;

    @FindBy(name = "addr")
    private WebElement addressInput;

    @FindBy(name = "city")
    private WebElement cityInput;

    @FindBy(name = "state")
    private WebElement stateInput;

    @FindBy(name = "pinno")
    private WebElement pinInput;

    @FindBy(name = "telephoneno")
    private WebElement mobileInput;

    @FindBy(name = "emailid")
    private WebElement emailInput;

    @FindBy(name = "sub")
    private WebElement submitBtn;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successMessage;

    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void goToNewCustomerPage() {
        wait.until(ExpectedConditions.elementToBeClickable(newCustomerLink)).click();
    }

    public void enterCustomerDetails(String name, String gender, String dob, String address,
                                     String city, String state, String pin, String mobile,
                                     String email) {
        wait.until(ExpectedConditions.visibilityOf(customerNameInput)).sendKeys(name);

        if (gender.equalsIgnoreCase("male")) {
            maleRadio.click();
        } else {
            femaleRadio.click();
        }

        dobInput.sendKeys(dob);
        addressInput.sendKeys(address);
        cityInput.sendKeys(city);
        stateInput.sendKeys(state);
        pinInput.sendKeys(pin);
        mobileInput.sendKeys(mobile);
        emailInput.sendKeys(email);
        
    }

    public void submitForm() {
        submitBtn.click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }
}
