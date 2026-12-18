package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);

	@Given("User Launches the application")
	public void user_launches_the_application() {
//		String actual = lp.loginVali2();
//		Assert.assertEquals(actual, "Dashboard");
//		System.out.println(actual);
	}

	@Then("User Sucessfully lauches application")
	public void user_sucessfully_lauches_application() {

	}

	@When("user clicks the guest option in the dashboard")
	public void user_clicks_the_guest_option_in_the_dashboard() {
		lp.guestOpt();
	}

	@When("user clicks the 2FA view option")
	public void user_clicks_the_2fa_view_option() {
		lp.f2aView();
	}

	@When("user clicks yes option")
	public void user_clicks_yes_option() {
		lp.yesOpt();
	}

	@Then("logout sucessfull")
	public void logout_sucessfull() {
		String actual = lp.logOutVali();
		Assert.assertEquals(actual, "Logout Successfull");
	}

	@When("user enters the {string} in the organisation code field")
	public void user_enters_the_in_the_organisation_code_field(String OrganisationCode) {
		lp.orgCodeField(OrganisationCode);
	}

	@When("user enters the {string} in the mail field")
	public void user_enters_the_in_the_mail_field(String WorkEmail) {
		lp.emailField(WorkEmail);
	}

	@When("user eners the {string} in the password field")
	public void user_eners_the_in_the_password_field(String Password) {
		lp.passField(Password);
	}

	@When("user clicks the sign in Button")
	public void user_clicks_the_sign_in_button() {
		lp.signButton();
	}

	@Then("user logged in sucessfully as {string}")
	public void user_logged_in_sucessfully_as(String Expected) {
		switch (Expected) {
		case "valid":
			String actual = lp.loginVali1();
			Assert.assertEquals(actual, "Select operational hub");
			System.out.println(actual);

			break;
		}
	}

	@Then("user clicks the launch button")
	public void user_clicks_the_launch_button() {
		lp.launchBtn();
	}

	@Then("User Navigates to Dashboard")
	public void user_navigates_to_dashboard() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

}
