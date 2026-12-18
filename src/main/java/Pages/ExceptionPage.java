package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class ExceptionPage {

	private Elementutils utils;

	private By exceptionBtn = By.xpath("//span[text()='Exceptions & Recovery']");
	private By exceptionVali = By.xpath("//h1[text()='Exceptions & Recovery']");

	public ExceptionPage(WebDriver driver) {
		utils = new Elementutils(driver);
	}

	public String exceptionVali() {
		return utils.getText(exceptionVali);

	}

	public void exceptionBtn() {
		utils.click(exceptionBtn);

	}

}
