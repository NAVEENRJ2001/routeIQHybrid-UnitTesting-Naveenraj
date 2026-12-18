package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class DashboardPage {

	private Elementutils utils;

	private By operationBtn = By.xpath("//span[text()='Operations Dashboard']");
	private By dashboardVali = By.xpath("//p[text()='Operations overview']");

	public DashboardPage(WebDriver driver) {
		this.utils = new Elementutils(driver);

	}

	public void operationBtn() {
		utils.click(operationBtn);

	}

	public String dashboardVali() {
		return utils.getText(dashboardVali);

	}

}
