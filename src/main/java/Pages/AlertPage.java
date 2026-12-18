package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class AlertPage {
	
	private Elementutils utils;
	
	private By alertBtn = By.xpath("//span[text()='Alert rules & Routing']");
	private By alertVali = By.xpath("//h1[text()='Alerts']");
	
	
	public AlertPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public void alertBtn() {
		utils.click(alertBtn);

	}
	public String alertVali() {
		return utils.getText(alertVali);
		

	}
	

}
