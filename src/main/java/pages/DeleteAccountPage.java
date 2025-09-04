package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DeleteAccountPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Delete Account']")
    private WebElement deleteAccountLink;

    @FindBy(name = "accountno")
    private WebElement accountIdInput;

    @FindBy(name = "AccSubmit")
    private WebElement submitBtn;

    public DeleteAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Navigate to Delete Account page
    public void goToDeleteAccountPage() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteAccountLink)).click();
    }

    // Enter Account ID
    public void enterAccountId(String accountId) {
        wait.until(ExpectedConditions.visibilityOf(accountIdInput)).clear();
        accountIdInput.sendKeys(accountId);
    }

    // Submit form
    public void submitDelete() {
        submitBtn.click();
    }

    // Handle alert messages (confirmation + success/failure)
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
