package com.qa.orangehrm.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends Basepage {
	final private By addemp = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");
	final private By fnTf = By.name("firstName");
	final private By mnTf = By.name("middleName");
	final private By lnTf = By.name("lastName");
	final private By saveBtn = By.xpath("//button[@type='submit']");
	
	
	public PIMPage(WebDriver driver) {
		super(driver);
	}
	public void clickonAddEmp() {
		ea.doClick(addemp);
		
	}
	
	public void createEmp(String fn, String mn, String ln) {
		ea.doEnterValue(fn, fnTf);
		ea.doEnterValue(mn, mnTf);
		ea.doEnterValue(ln, lnTf);
		ea.doClick(saveBtn);
		
		
	}
	

}
