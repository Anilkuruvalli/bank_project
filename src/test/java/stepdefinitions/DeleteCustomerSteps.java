package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.DeleteCustomerPage;
import utils.DriverFactory;

public class DeleteCustomerSteps {
    WebDriver driver;
    DeleteCustomerPage deleteCustomerPage;

    @When("I navigate to the Delete Customer page")
    public void i_navigate_to_the_delete_customer_page() {
        driver = DriverFactory.getDriver();
        deleteCustomerPage = new DeleteCustomerPage(driver);
        deleteCustomerPage.goToDeleteCustomerPage();
    }

    @When("I enter the customer ID {string}")
    public void i_enter_the_customer_id(String customerId) {
        deleteCustomerPage.enterCustomerId(customerId);
    }

    @When("I confirm the deletion")
    public void i_confirm_the_deletion() {
        deleteCustomerPage.submitDelete();
    }

    @Then("The customer should be deleted successfully")
    public void the_customer_should_be_deleted_successfully() {
        String firstAlert = deleteCustomerPage.handleAlertAndGetMessage(true);
        System.out.println("First Alert: " + firstAlert);

        String secondAlert = deleteCustomerPage.handleAlertAndGetMessage(true);
        System.out.println("Second Alert: " + secondAlert);

        if (!secondAlert.contains("Customer deleted Successfully")) {
            throw new AssertionError("Customer deletion failed. Message: " + secondAlert);
        }
    }
}
