package com.qa.orangehrm.utilities;

import java.time.Duration;
import java.util.NoSuchElementException;

import javax.swing.border.TitledBorder;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.qa.orangehrm.constants.WaitConstants;

public class WaitStratergy {
	protected WebDriver driver;
	FluentWait<WebDriver> fw;
	public WaitStratergy(WebDriver driver) {
		this.driver = driver;
		fw = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(WaitConstants.waittime))
				.pollingEvery(Duration.ofSeconds(WaitConstants.pollingtime)).ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);
		
	} 
	public WebElement checkforElementPresence(By locator) {
		return fw.until(ExpectedConditions.presenceOfElementLocated(locator));
		
	}
	public WebElement waitforVisibility(By locator) {
		return fw.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	public WebElement waitforClickable(By locator) {
		return fw.until(ExpectedConditions.elementToBeClickable(locator));
		
	}
	public boolean waitForUrl(String url) {
		return fw.until(ExpectedConditions.urlContains(url));
		
	}
	public boolean waitForTitle(String title) {
		return fw.until(ExpectedConditions.titleContains(title));
		
	}
	public Alert waitForAlert() {
		return fw.until(ExpectedConditions.alertIsPresent());
		
	}
	public WebDriver waitForFrame(int index) {
		return fw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(index));
		
	}
	public WebDriver waitForFrame(String nameorid) {
		return fw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameorid));
		
	}
	
	
		
	}
	


