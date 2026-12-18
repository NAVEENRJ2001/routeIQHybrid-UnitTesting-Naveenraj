package Pages;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Utilities.Elementutils;

public class CustomerPage {

	private Elementutils utils;

	private By customerBtn = By.xpath("//a[@href='/app/customers']");
	private By customerVali = By.xpath("//h1[text()='Customers & locations']");
	private By customerTable = By.xpath("//section[@aria-label=\"Customers and delivery locations table\"]//tbody/tr");
	private By addCustomerBtn = By.xpath("//button[text()='Add customer']");
	private By customerType = By.xpath("//button[text()='Industrial Factory']");
	private By customerCodeField = By.xpath("//input[@name='customerCode']");
	private By customerNameField = By.xpath("//input[@name='name']");
	private By gstField = By.xpath("//input[@name='gstin']");
	private By primaryPersonField = By.xpath("//input[@name='contactPerson']");
	private By contactNumberField = By.xpath("//input[@name='phone']");
	private By contactEmailField = By.xpath("//input[@name='email']");
	private By address1Field = By.xpath("//input[@name='addressLine1']");
	private By address2Field = By.xpath("//input[@name='addressLine2']");
	private By landmarkField = By.xpath("//input[@name='landmark']");
	private By cityFieldCus = By.xpath("//input[@name='city']");
	private By stateField = By.xpath("//input[@name='state']");
	private By pinCodeField = By.xpath("//input[@name='pincode']");
	private By hubZoneDD = By.xpath("//select[@name='zoneName']");
	private By locationValue = By.xpath("//button[text()='100']");
	private By locationSliderBar = By.xpath("//input[@type='range']");
	private By vehRestrictionField = By.xpath("//input[@name='vehicleRestrictions']");
	private By gateEntryField = By.xpath("//input[@name='deliveryInstructions']");
	private By saveCustomerBtn = By.xpath("//button[text()='Save customer']");
	private By customerCreatedVali = By.xpath("//div[text()='Customer created']");
	private By sidebar = By.cssSelector("nav,aside");

	public CustomerPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void customerBtn() {
		utils.click(customerBtn);

	}

	public String customerVali() {
		return utils.getText(customerVali);

	}

	public int customerTable() {
		return utils.getSize(customerTable);

	}

	public void addCustomerBtn() {
		utils.click(addCustomerBtn);

	}

	public void customerType() {
		utils.click(customerType);

	}

	public void customerCodeField(String code) {
		utils.sendKeys(customerCodeField, code);

	}

	public void customerNameField(String name) {
		utils.sendKeys(customerNameField, name);

	}

	public void gstField(String gst) {
		utils.sendKeys(gstField, gst);

	}

	public void primaryPersonField(String primary) {
		utils.sendKeys(primaryPersonField, primary);

	}

	public void contactNumberField(String number) {
		utils.sendKeys(contactNumberField, number);

	}

	public void contactEmailField(String email) {
		utils.sendKeys(contactEmailField, email);

	}

	public void address1Field(String ad1) {
		utils.sendKeys(address1Field, ad1);

	}

	public void address2Field(String ad2) {
		utils.sendKeys(address2Field, ad2);

	}

	public void landmarkField(String landmark) {
		utils.sendKeys(landmarkField, landmark);

	}

	public void cityFieldCus(String city) {
		utils.sendKeys(cityFieldCus, city);

	}

	public void stateField(String state) {
		utils.sendKeys(stateField, state);

	}

	public void pinCodeField(String pin) {
		utils.sendKeys(pinCodeField, pin);

	}

	public void hubZoneDD(String hub) {
		utils.selectByVisibleText(hubZoneDD, hub);

	}

	public void locationValue() {
		utils.click(locationValue);

	}

	public void locationSliderBar() {
		utils.slider(locationSliderBar);

	}

	public void vehRestrictionField(String restriction) {
		utils.sendKeys(vehRestrictionField, restriction);

	}

	public void gateEntryField(String gateentry) {
		utils.sendKeys(gateEntryField, gateentry);

	}

	public void saveCustomerBtn() {
		utils.click(saveCustomerBtn);

	}

	public String customerCreatedVali() {
		return utils.getText(customerCreatedVali);

	}

	public void vehicleresmoveto() {
		utils.moveToTheElement(vehRestrictionField);

	}
	public void sidebar() {
		utils.scrollSideBar(customerBtn);

	}

}
