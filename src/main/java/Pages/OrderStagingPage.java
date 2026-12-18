package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;


public class OrderStagingPage {

	private Elementutils utils;
	

	private By orderModuleBtn = By.xpath("//span[text()='Order & Staging']");
	private By orderVali = By.xpath("//h1[text()='Orders']");
	private By OrdertableVali = By.xpath("//*[starts-with(normalize-space(text()),'RIQ-')]");
	private By importButton = By.xpath("//button[text()='Import Orders']");
	private By uploadFile = By.xpath("//button[text()='Upload File']");
	private By createOrderBtn = By.xpath("//button[text()='Create order manually']");
	private By customerField = By.xpath("//input[@name='customerName']");
	private By contactField = By.xpath("//input[@name='contactNumber']");
	private By addressField = By.xpath("//input[@name='address']");
	private By cityField = By.xpath("//input[@name='city']");
	private By pinField = By.xpath("//input[@name='pincode']");
	private By latiField = By.xpath("//input[@name='latitude']");
	private By longiField = By.xpath("//input[@name='longitude']");
	private By weightField = By.xpath("//input[@name='weight']");
	private By volField = By.xpath("//input[@name='volume']");
	private By priorityDd = By.xpath("//select[@name='priority']");
	private By deliveryAreaField = By.xpath("//input[@name='deliveryZone']");
	private By deliverydate = By.xpath("//input[@name='deliveryDate']");
	private By fromTime = By.xpath("//input[@name='timeFrom']");
	private By toTime = By.xpath("//input[@name='timeTo']");
	private By saveOrderBtn = By.xpath("//button[text()='Create Order']");
	private By validateBtn = By.xpath("//button[text()='Validate and Continue']");

	public OrderStagingPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void orderModuleBtn() {
		utils.click(orderModuleBtn);

	}

	public String orderVali() {
		return utils.getText(orderVali);

	}

	public int OrdertableVali() {
		return utils.getSize(OrdertableVali);

	}

	public void importButton() {
		utils.click(importButton);

	}

	public void uploadFile() {
		utils.click(uploadFile);
		utils.uploadFileWithWait(uploadFile, "C:\\Users\\Admin\\Downloads\\RouteIQ_Order_Template (3)");

	}

	public void createOrderBtn() {
		utils.click(createOrderBtn);

	}

	public void customerField(String customer) {
		utils.sendKeys(customerField, customer);

	}

	public void contactField(String contact) {
		utils.sendKeys(contactField, contact);

	}

	public void addressField(String address) {
		utils.sendKeys(addressField, address);

	}

	public void cityField(String city) {
		utils.sendKeys(cityField, city);

	}

	public void pinField(String pin) {
		utils.sendKeys(pinField, pin);

	}

	public void latiField(String lati) {
		utils.sendKeys(latiField, lati);

	}

	public void longiField(String longi) {
		utils.sendKeys(longiField, longi);

	}

	public void weightField(String weight) {
		utils.sendKeys(weightField, weight);

	}

	public void volField(String volume) {
		utils.sendKeys(volField, volume);

	}

	public void priorityDd(String priority) {
		utils.selectByVisibleText(priorityDd, priority);

	}

	public void deliveryAreaField(String delivery) {
		utils.sendKeys(deliveryAreaField, delivery);

	}

	public void deliverydate(String deliveryDate) {
		utils.sendKeys(deliverydate, deliveryDate);

	}

	public void fromTime(String from) {
		utils.sendKeys(fromTime, from);

	}

	public void toTime(String to) {
		utils.sendKeys(toTime, to);

	}

	public void saveOrderBtn() {
		utils.click(saveOrderBtn);

	}

	public void validateBtn() {
		utils.click(validateBtn);

	}

}
