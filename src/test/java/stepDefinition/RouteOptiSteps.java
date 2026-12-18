package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import Pages.RouteOptiPages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RouteOptiSteps {
	
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	RouteOptiPages rp = new RouteOptiPages(driver);

	
	
	
	@Given("user lauches application for Route Optimazation")
	public void user_lauches_application_for_route_optimazation() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}
	@Given("user logout into Application for Route Optimazation")
	public void user_logout_into_application_for_route_optimazation() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}
	@Given("user login into application  for Route Optimazation")
	public void user_login_into_application_for_route_optimazation() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}
	@When("user clicks the  Route Optimazation module button")
	public void user_clicks_the_route_optimazation_module_button() {
	    rp.routeOptiBtn();
	}
	@Then("user navigates to the  Route Optimazation module sucessfully")
	public void user_navigates_to_the_route_optimazation_module_sucessfully() {
		String actual = rp.routeOptiVali();
		Assert.assertEquals(actual, "Route optimization");
		System.out.println(actual);
	}


}
