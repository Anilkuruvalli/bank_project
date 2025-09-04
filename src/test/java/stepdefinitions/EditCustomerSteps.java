package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.EditCustomerPage;
import utils.DriverFactory;

public class EditCustomerSteps {
    WebDriver driver;
    EditCustomerPage editCustomerPage;

    @When("I navigate to the Edit Customer page")
    public void i_navigate_to_the_edit_customer_page() {
        driver = DriverFactory.getDriver();
        editCustomerPage = new EditCustomerPage(driver);
        editCustomerPage.goToEditCustomerPage();
    }

    @When("I enter customer ID {string} for editing")
    public void i_enter_customer_id_for_editing(String customerId) {
        editCustomerPage.enterCustomerId(customerId);
    }

    @When("I update the address to {string}")
    public void i_update_the_address_to(String newAddress) {
        editCustomerPage.updateAddress(newAddress);
    }

    @When("I submit the changes")
    public void i_submit_the_changes() {
        editCustomerPage.submitUpdate();
    }

    @Then("The customer details should be updated successfully")
    public void the_customer_details_should_be_updated_successfully() {
        String msg = editCustomerPage.getSuccessMessage();
        if (!msg.contains("Customer details updated Successfully")) {
            throw new AssertionError("Edit failed, got message: " + msg);
        }
    }
}
