package Pages;

import java.time.Instant;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class LoginPage {

	private Elementutils utils;

	private By guestOpt = By.xpath("(//p[text()='Guest'])[1]");
	private By f2aView = By.xpath("//button[text()='Logout']");
	private By yesOpt = By.xpath("//button[text()='Yes, Logout']");
	private By orgCodeField = By.xpath("//input[@placeholder='e.g. MAH-LOGIX']");
	private By emailField = By.xpath("//input[@placeholder='enter work email']");
	private By passField = By.xpath("//input[@placeholder='Enter password']");
	private By signButton = By.xpath("//button[text()='Sign in']");
	private By launchBtn = By.xpath("//span[text()='Launch Operations Dashboard']");
	private By loginVali2 = By.xpath("//h2[text()='RouteIQ']");
	private By logOutVali = By.xpath("//div[text()='Logout Successfull']");
	private By loginVali1 = By.xpath("//h1[text()='Select operational hub']");
	private By otpField = By.xpath("(//input[@inputmode='numeric'])[1]");

	public LoginPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void guestOpt() {
		utils.click(guestOpt);

	}

	public void f2aView() {
		utils.click(f2aView);

	}

	public void yesOpt() {
		utils.click(yesOpt);

	}

	public void orgCodeField(String code) {
		utils.sendKeys(orgCodeField, code);

	}

	public void emailField(String mail) {
		utils.sendKeys(emailField, mail);

	}

	public void passField(String pass) {
		utils.sendKeys(passField, pass);

	}

	public void signButton() {
		utils.click(signButton);

	}

	public void launchBtn() {
		utils.click(launchBtn);

	}

	public String loginVali2() {
		return utils.getText(loginVali2);

	}

	public String logOutVali() {
		return utils.getText(logOutVali);

	}

	public String loginVali1() {
		return utils.getText(loginVali1);

	}
	public void otpField(String otp, Instant requestTime) throws Exception {
		utils.getOTP(requestTime, otpField);

	}
	

}
