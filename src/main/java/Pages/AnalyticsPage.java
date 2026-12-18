package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class AnalyticsPage {
	
	private Elementutils utils;
	
	private By analyticsBtn = By.xpath("//span[text()='Analytics & Pilot Report']");
	private By analyticsVali = By.xpath("//h1[text()='Analytics']");
	
	public AnalyticsPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public void analyticsBtn() {
		utils.click(analyticsBtn);

	}
	public String analyticsVali() {
		return utils.getText(analyticsVali);
		

	}
	
	
	

}
