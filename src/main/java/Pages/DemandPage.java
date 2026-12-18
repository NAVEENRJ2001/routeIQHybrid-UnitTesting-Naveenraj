package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class DemandPage {

	private Elementutils utils;

	private By demandBtn = By.xpath("//span[text()='Demand Forecast']");
	private By demandVali = By.xpath("//h1[text()='Demand Forecast']");

	public DemandPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}

	public void demandBtn() {
		utils.click(demandBtn);

	}

	public String demandVali() {
		return utils.getText(demandVali);

	}

}
