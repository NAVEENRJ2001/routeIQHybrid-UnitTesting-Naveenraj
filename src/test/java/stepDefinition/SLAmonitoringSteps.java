package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import Pages.SLAMonitoringPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SLAmonitoringSteps {

	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	SLAMonitoringPage sp = new SLAMonitoringPage(driver);

	@Given("user lauches application for SLA Monitoring")
	public void user_lauches_application_for_sla_monitoring() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for SLA Monitoring")
	public void user_logout_into_application_for_sla_monitoring() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for SLA Monitoring")
	public void user_login_into_application_for_sla_monitoring() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the sla module button")
	public void user_clicks_the_sla_module_button() {
		sp.slaModuleBtn();
	}

	@Then("user naviagtes to the sla module sucessfully")
	public void user_naviagtes_to_the_sla_module_sucessfully() {
		String actual = sp.slaVali();
		Assert.assertEquals(actual, "SLA Monitoring");
		System.out.println(actual);
	}

}
