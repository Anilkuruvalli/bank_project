package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.DeleteAccountPage;
import utils.DriverFactory;

public class DeleteAccountSteps {
    WebDriver driver;
    DeleteAccountPage deleteAccountPage;

    @When("I navigate to the Delete Account page")
    public void i_navigate_to_the_delete_account_page() {
        driver = DriverFactory.getDriver();
        deleteAccountPage = new DeleteAccountPage(driver);
        deleteAccountPage.goToDeleteAccountPage();
    }

    @When("I enter account ID {string} for deletion")
    public void i_enter_account_id_for_deletion(String accountId) {
        deleteAccountPage.enterAccountId(accountId);
    }

    @When("I confirm the account deletion")
    public void i_confirm_the_account_deletion() {
        deleteAccountPage.submitDelete();
    }

    @Then("The account should be deleted successfully")
    public void the_account_should_be_deleted_successfully() {
        // First alert: confirmation
        String firstAlert = deleteAccountPage.handleAlertAndGetMessage(true);
        System.out.println("First Alert: " + firstAlert);

        // Second alert: success/failure
        String secondAlert = deleteAccountPage.handleAlertAndGetMessage(true);
        System.out.println("Second Alert: " + secondAlert);

        if (!secondAlert.contains("Account Deleted Sucessfully")) {
            throw new AssertionError("❌ Delete Account failed. Message: " + secondAlert);
        } else {
            System.out.println("✅ Account deleted successfully!");
        }
    }
}
