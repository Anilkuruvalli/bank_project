package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.NewAccountPage;
import utils.DriverFactory;

public class NewAccountSteps {
    WebDriver driver;
    NewAccountPage newAccountPage;

    @When("I navigate to the New Account page")
    public void i_navigate_to_the_new_account_page() {
        driver = DriverFactory.getDriver();
        newAccountPage = new NewAccountPage(driver);
        newAccountPage.goToNewAccountPage();
    }

    @When("I enter customer ID {string} for new account")
    public void i_enter_customer_id_for_new_account(String customerId) {
        newAccountPage.enterCustomerId(customerId);
    }

    @When("I select account type {string}")
    public void i_select_account_type(String accountType) {
        newAccountPage.selectAccountType(accountType);
    }

    @When("I enter initial deposit {string}")
    public void i_enter_initial_deposit(String deposit) {
        newAccountPage.enterInitialDeposit(deposit);
    }

    @When("I submit the new account form")
    public void i_submit_the_new_account_form() {
        newAccountPage.submitNewAccount();
    }

    @Then("The account should be created successfully")
    public void the_account_should_be_created_successfully() {
        String msg = newAccountPage.getSuccessMessage();
        if (!msg.contains("Account Generated Successfully")) {
            throw new AssertionError("❌ Account creation failed. Message: " + msg);
        } else {
            System.out.println("✅ " + msg);
        }
    }
}
