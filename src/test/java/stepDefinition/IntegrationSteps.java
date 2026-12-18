package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.IntegrationPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class IntegrationSteps {
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	IntegrationPage ip = new IntegrationPage(driver);
	
	
	
	@Given("user lauches application for Integration & Webhooks Module")
	public void user_lauches_application_for_integration_webhooks_module() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "RouteIQ");
		System.out.println(actual);
	}
	@Given("user logout into Application for Integration & Webhooks Module")
	public void user_logout_into_application_for_integration_webhooks_module() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}
	@Given("user login into application  Integration & Webhooks Module")
	public void user_login_into_application_integration_webhooks_module() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}
	@When("user clicks the Integration & Webhooks Module button")
	public void user_clicks_the_integration_webhooks_module_button() {
	    ip.integrationBtn();
	}
	@Then("user navigates to the Integration & Webhooks Module sucessfully")
	public void user_navigates_to_the_integration_webhooks_module_sucessfully() {
		String actual = ip.integrationVali();
		Assert.assertEquals(actual, "Integrations & Webhooks");
		System.out.println(actual);
	}


}
