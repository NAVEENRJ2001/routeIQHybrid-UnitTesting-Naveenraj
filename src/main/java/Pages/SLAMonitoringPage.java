package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class SLAMonitoringPage {

	private Elementutils utils;

	private By slaModuleBtn = By.xpath("//span[text()='SLA Monitoring']");
	private By slaVali = By.xpath("//h1[text()='SLA Monitoring']");

	public SLAMonitoringPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void slaModuleBtn() {
		utils.click(slaModuleBtn);

	}

	public String slaVali() {
		return utils.getText(slaVali);

	}

}
