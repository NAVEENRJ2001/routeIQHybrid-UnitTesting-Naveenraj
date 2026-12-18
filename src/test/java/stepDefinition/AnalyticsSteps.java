package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.AnalyticsPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AnalyticsSteps {
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	AnalyticsPage ap = new AnalyticsPage(driver);
	
	
	@Given("user lauches application for Analytics & Pilot report")
	public void user_lauches_application_for_analytics_pilot_report() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "RouteIQ");
		System.out.println(actual);
	}
	@Given("user logout into Application for Analytics & Pilot report")
	public void user_logout_into_application_for_analytics_pilot_report() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}
	@Given("user login into application  for Analytics & Pilot report")
	public void user_login_into_application_for_analytics_pilot_report() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}
	@When("user clicks the Analytics & Pilot report Module button")
	public void user_clicks_the_analytics_pilot_report_module_button() {
	   ap.analyticsBtn();
	}
	@Then("user navigates to the Analytics & Pilot report Module sucessfully")
	public void user_navigates_to_the_analytics_pilot_report_module_sucessfully() {
		String actual = ap.analyticsVali();
		Assert.assertEquals(actual, "Analytics");
		System.out.println(actual);
	}

}
