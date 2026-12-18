package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.ExceptionPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ExceptionSteps {

	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	ExceptionPage ep = new ExceptionPage(driver);

	@Given("user lauches application for Exception & Recovery")
	public void user_lauches_application_for_exception_recovery() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for Exception & Recovery")
	public void user_logout_into_application_for_exception_recovery() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for Exception & Recovery")
	public void user_login_into_application_for_exception_recovery() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the exception module")
	public void user_clicks_the_exception_module() {
		ep.exceptionBtn();
	}

	@Then("user navigates to the exception module sucessfully")
	public void user_navigates_to_the_exception_module_sucessfully() {
		String actual = ep.exceptionVali();
		Assert.assertEquals(actual, "Exceptions & Recovery");
		System.out.println(actual);
	}

}
