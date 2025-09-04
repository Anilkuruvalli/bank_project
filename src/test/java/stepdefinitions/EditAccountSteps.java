package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.EditAccountPage;
import utils.DriverFactory;

public class EditAccountSteps {
    WebDriver driver;
    EditAccountPage editAccountPage;

    @When("I navigate to the Edit Account page")
    public void i_navigate_to_the_edit_account_page() {
        driver = DriverFactory.getDriver();
        editAccountPage = new EditAccountPage(driver);
        editAccountPage.goToEditAccountPage();
    }

    @When("I enter account ID {string} for editing")
    public void i_enter_account_id_for_editing(String accountId) {
        editAccountPage.enterAccountId(accountId);
    }

    @When("I change the account type to {string}")
    public void i_change_the_account_type_to(String newType) {
        editAccountPage.changeAccountType(newType);
    }

    @When("I submit the account update")
    public void i_submit_the_account_update() {
        editAccountPage.submitUpdate();
    }

    @Then("The account details should be updated successfully")
    public void the_account_details_should_be_updated_successfully() {
        String msg = editAccountPage.getSuccessMessage();
        if (!msg.contains("Account details updated Successfully")) {
            throw new AssertionError("❌ Edit Account failed. Message: " + msg);
        } else {
            System.out.println("✅ " + msg);
        }
    }
}
