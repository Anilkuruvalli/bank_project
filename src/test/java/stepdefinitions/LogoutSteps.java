package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LogoutPage;
import utils.DriverFactory;

public class LogoutSteps {
    WebDriver driver;
    LogoutPage logoutPage;

    @When("I click the Logout link")
    public void i_click_the_logout_link() {
        driver = DriverFactory.getDriver();
        logoutPage = new LogoutPage(driver);
        logoutPage.clickLogout();
    }

    @Then("I should be logged out successfully")
    public void i_should_be_logged_out_successfully() {
        String alertMsg = logoutPage.handleLogoutAlert();
        System.out.println("Logout Alert: " + alertMsg);

        if (!alertMsg.contains("You Have Succesfully Logged Out!!")) {
            throw new AssertionError("❌ Logout failed. Alert message: " + alertMsg);
        }

        if (!logoutPage.isOnLoginPage()) {
            throw new AssertionError("❌ Not redirected to login page after logout.");
        }

        System.out.println("✅ Logout successful and redirected to login page.");
    }
}
