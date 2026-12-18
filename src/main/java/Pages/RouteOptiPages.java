package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class RouteOptiPages {
	
	private Elementutils utils;
	
	private By routeOptiBtn = By.xpath("//span[text()='Route Optimization']");
	private By routeOptiVali = By.xpath("//h1[text()='Route optimization']");
	
	public RouteOptiPages(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public void routeOptiBtn() {
		utils.click(routeOptiBtn);

	}
	public String routeOptiVali() {
		return utils.getText(routeOptiVali);
		

	}

}
