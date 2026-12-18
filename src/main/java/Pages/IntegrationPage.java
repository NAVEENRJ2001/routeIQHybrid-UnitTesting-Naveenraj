package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class IntegrationPage {
	
	private Elementutils utils;
	
	private By integrationBtn = By.xpath("//span[text()='Integrations & Webhooks']");
	private By integrationVali = By.xpath("//h1[text()='Integrations & Webhooks']");
	
	public IntegrationPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public void integrationBtn() {
		utils.click(integrationBtn);
	}
	public String integrationVali() {
		return utils.getText(integrationVali);
		

	}

}
