package com.qa.orangehrm.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecruitmentPage extends Basepage {
	final private By candidatetab=By.xpath("//a[.='Candidates']");
	final private By Add_button=By.xpath("(//button[@type='button'])[5]");
	final private By fntf = By.name("firstName");
	final private By mntf = By.name("middleName");
	final private By lntf = By.name("lastName");
	final private By emailtf = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
	final private By consent_btn=By.xpath("//span[@class='oxd-checkbox-input oxd-checkbox-input--active --label-right oxd-checkbox-input']");
	final private By save_btn=By.xpath("//button[@type='submit']");
	

	public RecruitmentPage(WebDriver driver) {
		super(driver);
		
	}
	public void clickOnCandidates() {
		ea.doClick(candidatetab);
		
	}
	public void clickOnAddButton() {
		ea.doClick(Add_button);
		
	}
	public void addDetails(String fn, String ln,String mn,String email) {
		ea.doEnterValue(fn, fntf);
		ea.doEnterValue(mn, mntf);
		ea.doEnterValue(ln, lntf);
		ea.doEnterValue(email, emailtf);
		ea.doClick(consent_btn);
		ea.doClick(save_btn);
		
	}
	
	

}
