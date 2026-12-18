package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class DispatchBoardPage {
	
	private Elementutils utils;
	
	private By dispatchBtn = By.xpath("//span[text()='Dispatch Board']");
	private By dispatchVali = By.xpath("//h1[text()='Dispatch Board']");
	
	public DispatchBoardPage(WebDriver driver) {
		this.utils =  new Elementutils(driver);
	}
	
	public void dispatchBtn() {
		utils.click(dispatchBtn);

	}
	public String dispatchVali() {
		return utils.getText(dispatchVali);

	}
	

}
