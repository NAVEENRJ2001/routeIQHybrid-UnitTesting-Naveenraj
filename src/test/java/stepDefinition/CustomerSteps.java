package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.CustomerPage;
import Pages.LoginPage;
import Utilities.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CustomerSteps {
	private FakerUtils fakeutils;
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	CustomerPage cp = new CustomerPage(driver);

	@Given("user lauches application for Customer & Geofences")
	public void user_lauches_application_for_customer_geofences() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for Customer & Geofences")
	public void user_logout_into_application_for_customer_geofences() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for Customer & Geofences")
	public void user_login_into_application_for_customer_geofences() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the Customer & Geofences module button")
	public void user_clicks_the_customer_geofences_module_button() {
		cp.sidebar();
		cp.customerBtn();
	}

	@Then("user navigates to the Customer & Geofences module sucessfully")
	public void user_navigates_to_the_customer_geofences_module_sucessfully() {
		String actual = cp.customerVali();
		Assert.assertEquals(actual, "Customers & locations");
		System.out.println(actual);
	}

	@Then("user validates the data in the Customer & Geofences table")
	public void user_validates_the_data_in_the_customer_geofences_table() {
		int count = cp.customerTable();
		System.out.println("Total counts:" + count);
		Assert.assertTrue(count > 1, "Expected more than 1 record :" + count);
	}

	@When("user clicks the customer module")
	public void user_clicks_the_customer_module() {
		cp.sidebar();
		cp.customerBtn();
	}

	@When("user clicks the add customer button")
	public void user_clicks_the_add_customer_button() {
		cp.addCustomerBtn();
	}

	@When("user select the customer type")
	public void user_select_the_customer_type() {
		cp.customerType();
	}

	@When("user enters the customer code")
	public void user_enters_the_customer_code() {
		String customerCode = fakeutils.getCustomerCode();
		cp.customerCodeField(customerCode);
				

	}

	@When("user enters the customer name")
	public void user_enters_the_customer_name() {
		String customerName = fakeutils.getName();
		cp.customerNameField(customerName);

	}

	@When("user enters the gst number")
	public void user_enters_the_gst_number() {
		String gstNumber = fakeutils.getGstNumber();
		cp.gstField(gstNumber);

	}

	@When("user enters the primary customer name")
	public void user_enters_the_primary_customer_name() {
		String PrimaryCusname = fakeutils.getName();
		cp.primaryPersonField(PrimaryCusname);

	}

	@When("user enters the dispatch member name")
	public void user_enters_the_dispatch_member_name() {
		String phoneNumber = fakeutils.getPhoneNumber();
		cp.contactNumberField(phoneNumber);

	}

	@When("user enters the Contact Email")
	public void user_enters_the_contact_email() {
         String email = fakeutils.getEmail();
         cp.contactEmailField(email);
	}

	@When("user enters the delivery address lane1")
	public void user_enters_the_delivery_address_lane1() {
         String address = fakeutils.getAddress();
         cp.address1Field(address);
	}

	@When("user enters the delivery address lane2")
	public void user_enters_the_delivery_address_lane2() {
          String streetAddress = fakeutils.getStreetAddress();
          cp.address2Field(streetAddress);
	}

	@When("user enters the {string} landmark")
	public void user_enters_the_landmark(String Landmark) {
		cp.landmarkField(Landmark);
	}

	@When("user enters the city")
	public void user_enters_the_city() {
        String city = fakeutils.getCity();
        cp.cityFieldCus(city);
	}

	@When("user enters the state")
	public void user_enters_the_state() {
         String state = fakeutils.getState();
         cp.stateField(state);
	}

	@When("user enters the pincode")
	public void user_enters_the_pincode() {
        String zipCode = fakeutils.getZipCode();
        cp.pinCodeField(zipCode);
	}

	@When("user select the {string} as staging zone")
	public void user_select_the_as_staging_zone(String HubZone) {
		cp.hubZoneDD(HubZone);
	}

	@When("user clicks the location value")
	public void user_clicks_the_location_value() {
		cp.locationValue();
	}

	@When("user drag the location")
	public void user_drag_the_location() {
		cp.locationSliderBar();
	}

	@When("user enters the {string} vehicle restriction")
	public void user_enters_the_vehicle_restriction(String VehicleRestriction) {
		cp.vehicleresmoveto();
		cp.vehRestrictionField(VehicleRestriction);
	}

	@When("user enters the {string} gate entry protocol")
	public void user_enters_the_gate_entry_protocol(String GateEntry) {
		cp.gateEntryField(GateEntry);
	}

	@When("user click save customer btn")
	public void user_click_save_customer_btn() {
		cp.saveCustomerBtn();
	}

	@Then("user saved the customer sucessfully")
	public void user_saved_the_customer_sucessfully() {
		String actual = cp.customerCreatedVali();
		Assert.assertEquals(actual, "Customer created");
		System.out.println(actual);
	}

}
