package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DeleteCustomerPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Delete Customer']")
    private WebElement deleteCustomerLink;

    @FindBy(name = "cusid")
    private WebElement customerIdInput;

    @FindBy(name = "AccSubmit")
    private WebElement submitBtn;

    public DeleteCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Navigate to Delete Customer page
    public void goToDeleteCustomerPage() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteCustomerLink)).click();
    }

    // Enter customer ID
    public void enterCustomerId(String customerId) {
        wait.until(ExpectedConditions.visibilityOf(customerIdInput)).clear();
        customerIdInput.sendKeys(customerId);
    }

    // Submit form
    public void submitDelete() {
        submitBtn.click();
    }

    // Handle alert messages (confirmation + success)
    public String handleAlertAndGetMessage(boolean accept) {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String message = alert.getText();
        if (accept) {
            alert.accept();
        } else {
            alert.dismiss();
        }
        return message;
    }
}
