package stepDefinition;

import org.openqa.selenium.WebDriver;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DispatchBoardSteps {
	
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	
	
	
	@Given("user lauches application for Dispatch Board")
	public void user_lauches_application_for_dispatch_board() {
	    
	}
	@Given("user logout into Application for Dispatch Board")
	public void user_logout_into_application_for_dispatch_board() {
	    
	}
	@Given("user login into application  for Dispatch Board")
	public void user_login_into_application_for_dispatch_board() {
	    
	}
	@When("user clicks the Dispatch Board Module button")
	public void user_clicks_the_dispatch_board_module_button() {
	    
	}
	@Then("user navigates to the Dispatch Board Module sucessfully")
	public void user_navigates_to_the_dispatch_board_module_sucessfully() {
	    
	}

	
	

}
