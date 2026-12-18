package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import Pages.OrderStagingPage;
import Utilities.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrderStagingSteps {
	private FakerUtils fakeutils;
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	OrderStagingPage op = new OrderStagingPage(driver);

	@Given("user lauches application for order & Staging")
	public void user_lauches_application_for_order_staging() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "Dashboard");
		System.out.println(actual);
	}

	@Given("user logout into Application for order & Staging")
	public void user_logout_into_application_for_order_staging() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for order & Staging")
	public void user_login_into_application_for_order_staging() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the order module button")
	public void user_clicks_the_order_module_button() {
		op.orderModuleBtn();
	}

	@Then("user navigates order module sucessfully")
	public void user_navigates_order_module_sucessfully() {
		String actual = op.orderVali();
		Assert.assertEquals(actual, "Orders");
		System.out.println(actual);
	}

	@Then("user validates the datas in order table")
	public void user_validates_the_datas_in_order_table() {
		int count = op.OrdertableVali();
		System.out.println("Total counts:" + count);
		Assert.assertTrue(count > 1, "Expected more than 1 record :" + count);
	}

	@When("user in order module")
	public void user_in_order_module() {
		op.orderModuleBtn();
	}

	@When("click import button")
	public void click_import_button() {
		op.importButton();
	}

	@When("uploads the file for order")
	public void uploads_the_file_for_order() {
		op.uploadFile();
	}

	@Then("File Uploaded Sucessfully")
	public void file_uploaded_sucessfully() {

	}

	@Then("user clicks the create manual order")
	public void user_clicks_the_create_manual_order() {
		op.createOrderBtn();
	}

	@Then("user enters the Customer name in the customer field")
	public void user_enters_the_customer_name_in_the_customer_field() {
		String customerName = fakeutils.getName();
		op.customerField(customerName);
	}

	@Then("user enters the Contact number in the contact field")
	public void user_enters_the_contact_number_in_the_contact_field() {
		String contactNo = fakeutils.getPhoneNumber();
		op.contactField(contactNo);
	}

	@Then("user enters the Address in the address field")
	public void user_enters_the_address_in_the_address_field() {
		String address = fakeutils.getAddress();
		op.addressField(address);
	}

	@Then("user enters the City in the city field")
	public void user_enters_the_city_in_the_city_field() {
		String city = fakeutils.getCity();
		op.cityField(city);
	}

	@Then("user enters the Pincode in the code field")
	public void user_enters_the_pincode_in_the_code_field() {
		String pincode = fakeutils.getZipCode();
		op.pinField(pincode);
	}

	@Then("user enters the {string} in the latitude field")
	public void user_enters_the_in_the_latitude_field(String Latitude) {
		op.latiField(Latitude);
	}

	@Then("user enters the {string} in the longitude field")
	public void user_enters_the_in_the_longitude_field(String Longitude) {
		op.longiField(Longitude);
	}

	@Then("user enters the {string} in the weight field")
	public void user_enters_the_in_the_weight_field(String Weight) {
		op.weightField(Weight);
	}

	@Then("user enters the {string} in the volume field")
	public void user_enters_the_in_the_volume_field(String Volume) {
		op.volField(Volume);
	}

	@Then("user enters the {string} in the priority field")
	public void user_enters_the_in_the_priority_field(String priority) {
		op.priorityDd(priority);
	}

	@Then("user enters the {string} zone in the delivery field")
	public void user_enters_the_zone_in_the_delivery_field(String Delivery) {
		op.deliveryAreaField(Delivery);
	}

	@Then("user enters the {string} of delivery")
	public void user_enters_the_of_delivery(String Date) {
		op.deliverydate(Date);
	}

	@Then("user enters the {string} time")
	public void user_enters_the_time(String From) {
		op.fromTime(From);
	}

	@Then("user enters the {string} time of delivery")
	public void user_enters_the_time_of_delivery(String To) {
		op.toTime(To);
	}

	@Then("user clicks the create order button")
	public void user_clicks_the_create_order_button() {
		op.saveOrderBtn();
	}

	@Then("user sucessfully craeted the order as {string}")
	public void user_sucessfully_craeted_the_order_as(String valid) throws InterruptedException {
		// Thread.sleep(5000);
		// op.validateBtn();
	}

}
