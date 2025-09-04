package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditCustomerPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Edit Customer']")
    private WebElement editCustomerLink;

    @FindBy(name = "cusid")
    private WebElement customerIdInput;

    @FindBy(name = "AccSubmit")
    private WebElement submitBtn;

    @FindBy(name = "addr")
    private WebElement addressInput;

    @FindBy(name = "sub")
    private WebElement updateBtn;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successMessage;

    public EditCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void goToEditCustomerPage() {
        wait.until(ExpectedConditions.elementToBeClickable(editCustomerLink)).click();
    }

    public void enterCustomerId(String id) {
        wait.until(ExpectedConditions.visibilityOf(customerIdInput)).sendKeys(id);
        submitBtn.click();
    }

    public void updateAddress(String newAddress) {
        wait.until(ExpectedConditions.visibilityOf(addressInput)).clear();
        addressInput.sendKeys(newAddress);
    }

    public void submitUpdate() {
        updateBtn.click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }
}
