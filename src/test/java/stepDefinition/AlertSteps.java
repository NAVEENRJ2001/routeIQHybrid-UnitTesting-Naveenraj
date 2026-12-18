package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.AlertPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AlertSteps {
	
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	AlertPage alp = new AlertPage(driver);
	
	@Given("user lauches application for Alert rules & Routing Module")
	public void user_lauches_application_for_alert_rules_routing_module() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "RouteIQ");
		System.out.println(actual);
	}
	@Given("user logout into Application for Alert rules & Routing Module")
	public void user_logout_into_application_for_alert_rules_routing_module() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}
	@Given("user login into application Alert rules & Routing Module")
	public void user_login_into_application_alert_rules_routing_module() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}
	@When("user clicks the Alert rules & Routing Module button")
	public void user_clicks_the_alert_rules_routing_module_button() {
	    alp.alertBtn();
	}
	@Then("user navigates to the Alert rules & Routing Module sucessfully")
	public void user_navigates_to_the_alert_rules_routing_module_sucessfully() {
		String actual = alp.alertVali();
		Assert.assertEquals(actual, "Alerts");
		System.out.println(actual);
	}

}
