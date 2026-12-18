package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.Elementutils;

public class AuditPage {
	
	private Elementutils utils;
	
	private By auditBtn = By.xpath("//span[text()='Audit & Compliance Log']");
	private By auditVali = By.xpath("//h1[text()='Audit & Compliance']");
	
	public AuditPage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public void auditBtn() {
		utils.click(auditBtn);

	}
	public String auditVali() {
		return utils.getText(auditVali);
		

	}
	

}
