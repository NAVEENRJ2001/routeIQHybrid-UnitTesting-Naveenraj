package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.AuditPage;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuditSteps {
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	AuditPage aup = new AuditPage(driver);
	
	@Given("user lauches application for Audit & Compliance report")
	public void user_lauches_application_for_audit_compliance_report() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "RouteIQ");
		System.out.println(actual);
	}
	@Given("user logout into Application for Audit & Compliance report")
	public void user_logout_into_application_for_audit_compliance_report() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}
	@Given("user login into application  for Audit & Compliance report")
	public void user_login_into_application_for_audit_compliance_report() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}
	@When("user clicks the Audit & Compliance Module button")
	public void user_clicks_the_audit_compliance_module_button() {
	    aup.auditBtn();
	}
	@Then("user navigates to the Audit & Compliance Module sucessfully")
	public void user_navigates_to_the_audit_compliance_module_sucessfully() {
		String actual = aup.auditVali();
		Assert.assertEquals(actual, "Audit & Compliance");
		System.out.println(actual);
	}

}
