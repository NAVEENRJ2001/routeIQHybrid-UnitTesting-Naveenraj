package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.DashboardPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardSteps {

	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	DashboardPage dp = new DashboardPage(driver);

	@Given("user lauches application")
	public void user_lauches_application() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application")
	public void user_logout_into_application() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();

	}

	@Given("user login into application")
	public void user_login_into_application() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the operation dashboard button")
	public void user_clicks_the_operation_dashboard_button() {
		dp.operationBtn();
	}

	@Then("user navigates to the dashboard")
	public void user_navigates_to_the_dashboard() {
		String actual = dp.dashboardVali();
		Assert.assertEquals(actual, "OPERATIONS OVERVIEW");
		System.out.println(actual);
	}

}
