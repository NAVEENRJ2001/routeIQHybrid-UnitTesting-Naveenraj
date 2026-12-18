package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.DemandPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DemandSteps {

	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	DemandPage dep = new DemandPage(driver);

	@Given("user lauches application for Demand Forecast")
	public void user_lauches_application_for_demand_forecast() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for Demand Forecast")
	public void user_logout_into_application_for_demand_forecast() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for Demand Forecast")
	public void user_login_into_application_for_demand_forecast() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the demand module")
	public void user_clicks_the_demand_module() {
		dep.demandBtn();
	}

	@Then("user navigates to the demand module sucessfully")
	public void user_navigates_to_the_demand_module_sucessfully() {
		String actual = dep.demandVali();
		Assert.assertEquals(actual, "Demand Forecast");
		System.out.println(actual);
	}

}
