package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.NewCustomerPage;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

public class CustomerSteps {
    WebDriver driver;
    LoginPage loginPage;
    NewCustomerPage newCustomerPage;

    @Given("I am logged into the Bank Project")
    public void i_am_logged_into_the_bank_project() {
        driver = DriverFactory.getDriver();
        driver.get("https://demo.guru99.com/V1/index.php");
        loginPage = new LoginPage(driver);
        loginPage.enterUsername("mngr632644");  // your test credentials
        loginPage.enterPassword("UbysAqu");
        loginPage.clickLogin();
        newCustomerPage = new NewCustomerPage(driver);
    }

    @When("I navigate to the New Customer page")
    public void i_navigate_to_the_new_customer_page() {
        newCustomerPage.goToNewCustomerPage();
    }

    @When("I enter customer details:")
    public void i_enter_customer_details(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        Map<String, String> data = rows.get(0);

        newCustomerPage.enterCustomerDetails(
                data.get("name"),
                data.get("gender"),
                data.get("dob"),
                data.get("address"),
                data.get("city"),
                data.get("state"),
                data.get("pin"),
                data.get("mobile"),
                data.get("email")
               
        );
    }

    @When("I submit the customer form")
    public void i_submit_the_customer_form() {
        newCustomerPage.submitForm();
    }

    @Then("The customer should be created successfully")
    public void the_customer_should_be_created_successfully() {
        String msg = newCustomerPage.getSuccessMessage();
        if (!msg.contains("Customer Registered Successfully")) {
            throw new AssertionError("Customer not created, found message: " + msg);
        }
        DriverFactory.quitDriver();
    }
}
