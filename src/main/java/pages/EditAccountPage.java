package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditAccountPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[text()='Edit Account']")
    private WebElement editAccountLink;

    @FindBy(name = "accountno")
    private WebElement accountIdInput;

    @FindBy(name = "AccSubmit")
    private WebElement submitBtn;

    @FindBy(name = "a_type")
    private WebElement accountTypeDropdown;

    @FindBy(name = "AccSubmit")
    private WebElement updateBtn;

    @FindBy(xpath = "//p[@class='heading3']")
    private WebElement successMessage;

    public EditAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void goToEditAccountPage() {
        wait.until(ExpectedConditions.elementToBeClickable(editAccountLink)).click();
    }

    public void enterAccountId(String accountId) {
        wait.until(ExpectedConditions.visibilityOf(accountIdInput)).clear();
        accountIdInput.sendKeys(accountId);
        submitBtn.click();
    }

    public void changeAccountType(String newType) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(accountTypeDropdown)));
        select.selectByVisibleText(newType);
    }

    public void submitUpdate() {
        updateBtn.click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }
}
