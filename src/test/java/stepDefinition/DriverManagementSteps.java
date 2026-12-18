package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.DriverManagementPage;
import Pages.LoginPage;
import Utilities.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DriverManagementSteps {
	private FakerUtils fakeutils;
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	DriverManagementPage dmp = new DriverManagementPage(driver);

	@Given("user lauches application for Driver Management")
	public void user_lauches_application_for_driver_management() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for Driver Management")
	public void user_logout_into_application_for_driver_management() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for Driver Management")
	public void user_login_into_application_for_driver_management() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the Driver Management module button")
	public void user_clicks_the_driver_management_module_button() {
		dmp.driverBtn();
	}

	@Then("user navigates to the Driver Managementes module sucessfully")
	public void user_navigates_to_the_driver_managementes_module_sucessfully() {
		String actual = dmp.driverVali();
		Assert.assertEquals(actual, "Drivers");
		System.out.println(actual);
	}

	@Then("user validates the data in the Driver Management table")
	public void user_validates_the_data_in_the_driver_management_table() {
		int count = dmp.driverTable();
		System.out.println("Total counts:" + count);
		Assert.assertTrue(count > 1, "Expected more than 1 record :" + count);
	}

	@When("user clicks the driver module")
	public void user_clicks_the_driver_module() {
		dmp.driverBtn();
	}

	@Then("user clicks the add driver button")
	public void user_clicks_the_add_driver_button() {
		dmp.addDriverBtn();
	}

	@When("user enters Name of the Driver")
	public void user_enters_name_of_the_driver() {
	    String DriverName = fakeutils.getName();
	    dmp.driverNameField(DriverName);
	}
	@When("user enters the Contact number of the Driver")
	public void user_enters_the_contact_number_of_the_driver() {
	    String phoneNumber = fakeutils.getPhoneNumber();
	    dmp.driverContactField(phoneNumber);
	}
	@When("user enters the Emergency contact number of the Driver")
	public void user_enters_the_emergency_contact_number_of_the_driver() {
	    String phoneNumber = fakeutils.getPhoneNumber();
	    dmp.driverEmerField(phoneNumber);
	}
	@When("user enters the {string} date of birth of the Driver")
	public void user_enters_the_date_of_birth_of_the_driver(String DOB) {
	   dmp.dateOfBirthField(DOB);
	}
	@When("user enters the Aathar number of the Driver")
	public void user_enters_the_aathar_number_of_the_driver() {
	    String adharNumber = fakeutils.getAdharNumber();
	    dmp.adharField(adharNumber);
	}
	@When("user enters the driving license number of the Driver")
	public void user_enters_the_driving_license_number_of_the_driver() {
	   String licenceNumber = fakeutils.getLicenceNumber();
	   dmp.licenceNumber(licenceNumber);
	}

	
	@Then("user enters the {string} date of the license")
	public void user_enters_the_date_of_the_license(String Expiry) {
		dmp.licenseExpiry(Expiry);
	}

	@Then("user select the license class")
	public void user_select_the_license_class() {
		dmp.licenseType();
	}

	@Then("user upload the license pic")
	public void user_upload_the_license_pic() {
		dmp.uploadLicense();
	}

	@Then("user select the {string} node of the good")
	public void user_select_the_node_of_the_good(String Terminal) {
		dmp.terminalFieldDD(Terminal);
	}

	@Then("user select the {string} of delivery")
	public void user_select_the_of_delivery(String Corridor) {
		dmp.corridorFieldDD(Corridor);
	}

	@Then("user select the shift")
	public void user_select_the_shift() {
		dmp.shiftBtn();
	}

	@Then("user click the add driver button")
	public void user_click_the_add_driver_button() {
		dmp.saveDriverBtn();
	}

	@Then("user sucessfully added driver")
	public void user_sucessfully_added_driver() {
		String actual = dmp.addDriverVali();
		Assert.assertEquals(actual, "Naveenraj");
		System.out.println(actual);
	}

}
