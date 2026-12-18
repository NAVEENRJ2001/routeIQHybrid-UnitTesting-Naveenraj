package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class FleetPage {

	private Elementutils utils;

	private By fleetBtn = By.xpath("//span[text()='Fleet Management']");
	private By fleetVali = By.xpath("//h1[text()='Fleet']");
	private By fleetTable = By.xpath("//section[@aria-label='Fleet vehicles table']//tbody/tr");
	private By addVehicleBtn = By.xpath("//button[text()='Add vehicle']");
	private By registrationField = By.xpath("//input[@name='registrationNumber']");
	private By modelField = By.xpath("//input[@name='makeModel']");
	private By fuelType = By.xpath("//button[text()='Electric (EV)']");
	private By payloadField = By.xpath("//input[@name='payloadCapacityKg']");
	private By volumeField = By.xpath("//input[@name='volumetricCapacityCbm']");
	private By bodyTypeDD = By.xpath("//select[@name='bodyType']");
	private By telematicFiled = By.xpath("//input[@name='telematicsUnit']");
	private By initialField = By.xpath("//input[@name='odometerKm']");
	private By fuelLevelField = By.xpath("//input[@name='fuelLevel']");
	private By homeTerminalFieldDD = By.xpath("//select[@name='homeTerminal']");
	private By driverFieldDD = By.xpath("//select[@name='assignedDriver']");
	private By addCoriddorDD = By.xpath(
			"//select[@class='h-7 rounded-md border border-border bg-card px-2 text-[11px] text-foreground focus:outline-none']");
	private By registerVehBtn = By.xpath("//button[text()='Register & activate vehicle']");
	private By vehRegVali = By.xpath("//div[text()='Vehicle registered.']");

	public FleetPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void fleetBtn() {
		utils.click(fleetBtn);

	}

	public String fleetVali() {
		return utils.getText(fleetVali);

	}

	public int fleetTable() {
		return utils.getSize(fleetTable);

	}

	public void addVehicleBtn() {
		utils.click(addVehicleBtn);

	}

	public void registrationField(String regNo) {
		utils.sendKeys(registrationField, regNo);

	}

	public void modelField(String model) {
		utils.sendKeys(modelField, model);

	}

	public void fuelType() {
		utils.click(fuelType);

	}

	public void payloadField(String payload) {
		utils.sendKeys(payloadField, payload);

	}

	public void volumeField(String volume) {
		utils.sendKeys(volumeField, volume);

	}

	public void bodyTypeDD(String body) {
		utils.selectByVisibleText(bodyTypeDD, body);

	}

	public void telematicFiled(String telematic) {
		utils.sendKeys(telematicFiled, telematic);

	}

	public void initialField(String initial) {
		utils.sendKeys(initialField, initial);

	}

	public void fuelLevelField(String fuelLevel) {
		utils.sendKeys(fuelLevelField, fuelLevel);

	}

	public void homeTerminalFieldDD(String homeTerminal) {
		utils.selectByVisibleText(homeTerminalFieldDD, homeTerminal);

	}

	public void driverFieldDD(String driver) {
		utils.selectByVisibleText(driverFieldDD, driver);

	}

	public void addCoriddorDD(String corridor) {
		utils.selectByVisibleText(addCoriddorDD, corridor);

	}

	public void registerVehBtn() {
		utils.click(registerVehBtn);

	}

	public String vehRegVali() {
		return utils.getText(vehRegVali);

	}

}
