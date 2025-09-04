package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewAccountPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='New Account']")
    private WebElement newAccountLink;

    @FindBy(name = "cusid")
    private WebElement customerIdInput;

    @FindBy(name = "selaccount")
    private WebElement accountTypeDropdown;

    @FindBy(name = "inideposit")
    private WebElement initialDepositInput;

    @FindBy(name = "button2")
    private WebElement submitBtn;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successMessage;

    public NewAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void goToNewAccountPage() {
        wait.until(ExpectedConditions.elementToBeClickable(newAccountLink)).click();
    }

    public void enterCustomerId(String customerId) {
        wait.until(ExpectedConditions.visibilityOf(customerIdInput)).clear();
        customerIdInput.sendKeys(customerId);
    }

    public void selectAccountType(String accountType) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(accountTypeDropdown)));
        select.selectByVisibleText(accountType);
    }

    public void enterInitialDeposit(String deposit) {
        wait.until(ExpectedConditions.visibilityOf(initialDepositInput)).clear();
        initialDepositInput.sendKeys(deposit);
    }

    public void submitNewAccount() {
        submitBtn.click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }
}
