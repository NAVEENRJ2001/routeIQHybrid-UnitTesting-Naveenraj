package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.FleetPage;
import Pages.LoginPage;
import Utilities.FakerUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FleetSteps {
private FakerUtils fakeutils = new FakerUtils();
	WebDriver driver = driverFactory.getDriver();
	LoginPage lp = new LoginPage(driver);
	FleetPage fp = new FleetPage(driver);

	@Given("user lauches application for Fleet Management")
	public void user_lauches_application_for_fleet_management() {
		String actual = lp.loginVali2();
		Assert.assertEquals(actual, "RouteIQ");
		System.out.println(actual);
	}

	@Given("user logout into Application for Fleet Management")
	public void user_logout_into_application_for_fleet_management() {
		lp.guestOpt();
		lp.f2aView();
		lp.yesOpt();
	}

	@Given("user login into application  for Fleet Management")
	public void user_login_into_application_for_fleet_management() {
		lp.orgCodeField("MAH-LOGIX");
		lp.emailField("testingteamkiaq@gmail.com");
		lp.passField("Testing@123456");
		lp.signButton();
		lp.launchBtn();
	}

	@When("user clicks the fleet management module button")
	public void user_clicks_the_fleet_management_module_button() {
		fp.fleetBtn();
	}

	@Then("user navigates to the module sucessfully")
	public void user_navigates_to_the_module_sucessfully() {
		String actual = fp.fleetVali();
		Assert.assertEquals(actual, "Fleet");
		System.out.println(actual);
	}

	@Then("user validates the data in the fleet table")
	public void user_validates_the_data_in_the_fleet_table() {
		int count = fp.fleetTable();
		System.out.println("Total counts:" + count);
		Assert.assertTrue(count > 1, "Expected more than 1 record :" + count);
	}

	@When("user on fleet management")
	public void user_on_fleet_management() {
		fp.fleetBtn();
	}

	@When("user clicks the add vehicle button")
	public void user_clicks_the_add_vehicle_button() {
		fp.addVehicleBtn();
	}

	@When("user enter Registration number in the column")
	public void user_enter_registration_number_in_the_column() {
	    String regisNo = fakeutils.getVehicleNumber();
	    fp.registrationField(regisNo);
	}

	@When("user enters {string} of vehicle")
	public void user_enters_of_vehicle(String Model) {
		fp.modelField(Model);
	}

	@When("user select the fuel type")
	public void user_select_the_fuel_type() {
		fp.fuelType();
	}

	@When("user enters the {string} capacity")
	public void user_enters_the_capacity(String Payload) {
		fp.payloadField(Payload);
	}

	@When("user enters the {string} capacity of vehicle")
	public void user_enters_the_capacity_of_vehicle(String Volume) {
		fp.volumeField(Volume);
	}

	@When("user select the {string} type of vehicle")
	public void user_select_the_type_of_vehicle(String Body) {
		fp.bodyTypeDD(Body);
	}

	@When("user enters the {string} telemertics")
	public void user_enters_the_telemertics(String ODB) {
		fp.telematicFiled(ODB);
	}

	@When("user enters the {string} odometer")
	public void user_enters_the_odometer(String Initial) {
		fp.initialField(Initial);
	}

	@When("user enters the {string} calibration")
	public void user_enters_the_calibration(String Fuel) {
		fp.fuelLevelField(Fuel);
	}

	@When("user select the {string} mode")
	public void user_select_the_mode(String HomeTerminal) {
		fp.homeTerminalFieldDD(HomeTerminal);
	}

	@When("user select the {string} of the vehicle")
	public void user_select_the_of_the_vehicle(String Driver) {
		fp.driverFieldDD(Driver);
	}

	@When("user select the {string} of vehicle")
	public void user_select_the_of_vehicle(String AddCorridor) {
		fp.addCoriddorDD(AddCorridor);
	}

	@When("user clicks the register button")
	public void user_clicks_the_register_button() {
		fp.registerVehBtn();
	}

	@Then("user add vehicle sucessfully")
	public void user_add_vehicle_sucessfully() {
		String actual = fp.vehRegVali();
		Assert.assertEquals(actual, "Vehicle registered.");
		System.out.println(actual);
	}

}
