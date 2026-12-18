package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class DriverManagementPage {

	private Elementutils utils;

	private By driverBtn = By.xpath("//span[text()='Driver Management']");
	private By driverVali = By.xpath("//h1[text()='Drivers']");
	private By driverTable = By.xpath("//section[@aria-label=\"Driver Management Table\"]//tbody/tr");
	private By addDriverBtn = By.xpath("//button[text()='+ Add Driver']");
	private By driverNameField = By.xpath("(//input[@type='text'])[3]");
	private By driverContactField = By.xpath("//input[@placeholder='Enter mobile number']");
	private By driverEmerField = By.xpath("//input[@placeholder='Enter emergency contact name & phone']");
	private By dateOfBirthField = By.xpath("(//input[@ type='date'])[1]");
	private By adharField = By.xpath("//input[@placeholder='XXXX-XXXX-4819']");
	private By licenceNumber = By.xpath("//input[@placeholder='Enter licence number']");
	private By licenseExpiry = By.xpath("(//input[@type='date'])[2]");
	private By licenseType = By.xpath("//span[text()='LCV (Light Commerical)']");
	private By uploadLicense = By.xpath("//label[text()='Upload']");
	private By terminalFieldDD = By.xpath(
			"(//select[@class='h-10 w-full border border-slate-600 bg-[#09172e] px-3 text-sm text-white outline-none focus:border-cyan-500 '])[1]");
	private By corridorFieldDD = By.xpath(
			"(//select[@class='h-10 w-full border border-slate-600 bg-[#09172e] px-3 text-sm text-white outline-none focus:border-cyan-500 '])[2]");
	private By shiftBtn = By.xpath("//p[text()='Afternoon Shift']");
	private By saveDriverBtn = By.xpath("//button[text()='Add Driver']");
	private By addDriverVali = By.xpath("//p[text()='Naveenraj']");

	public DriverManagementPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void driverBtn() {
		utils.click(driverBtn);

	}

	public String driverVali() {
		return utils.getText(driverVali);

	}

	public int driverTable() {
		return utils.getSize(driverTable);

	}

	public void addDriverBtn() {
		utils.click(addDriverBtn);

	}

	public void driverNameField(String name) {
		utils.sendKeys(driverNameField, name);

	}

	public void driverContactField(String contact) {
		utils.sendKeys(driverContactField, contact);

	}

	public void driverEmerField(String emergency) {
		utils.sendKeys(driverEmerField, emergency);

	}

	public void dateOfBirthField(String dob) {
		utils.sendKeys(dateOfBirthField, dob);

	}

	public void adharField(String aadhar) {
		utils.sendKeys(adharField, aadhar);

	}

	public void licenceNumber(String licNo) {
		utils.sendKeys(licenceNumber, licNo);

	}

	public void licenseExpiry(String licExp) {
		utils.sendKeys(licenseExpiry, licExp);

	}

	public void licenseType() {
		utils.click(licenseType);

	}

	public void uploadLicense() {
		utils.uploadFileWithWait(uploadLicense, "C:\\Users\\Admin\\Pictures\\Screenshots\\Amazon");

	}

	public void terminalFieldDD(String terminal) {
		utils.selectByValue(terminalFieldDD, terminal);

	}

	public void corridorFieldDD(String corridor) {
		utils.selectByVisibleText(corridorFieldDD, corridor);

	}

	public void shiftBtn() {
		utils.click(shiftBtn);

	}

	public void saveDriverBtn() {
		utils.click(saveDriverBtn);

	}

	public String addDriverVali() {
		return utils.getText(addDriverVali);

	}
}
