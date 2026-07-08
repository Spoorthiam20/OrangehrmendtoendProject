package com.qa.orangehrm.utilities;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DriverMethods extends BaseUtility{
	public DriverMethods(WebDriver driver) {
		super(driver);
	}
	public void openUrl(String url) {
		driver.get(url);
		
	}
	public String printTitle() {
		return driver.getTitle();
	}
	public String printurl() {
		return driver.getCurrentUrl();
	}
	public String printSourceCode() {
		return driver.getPageSource();
	}
	public void closeCurrentTab() {
		driver.close();
	}
	public void closeAllTab() {
		driver.quit();
	}
	public void maximizeBrowser() {
		driver.manage().window().maximize();
		
	}
	public void minimizeBrowser() {
		driver.manage().window().minimize();
		
	}
	public void fullscreenBrowser() {
		driver.manage().window().fullscreen();
		
	}
	public void navigateToUrl(String urll) {
		driver.navigate().to(urll);
		
	}
	public void goBackWard() {
		driver.navigate().forward();
		
	}
	public void doRefresh() {
		driver.navigate().refresh();
		
	}
	public String CurrentWinId() {
		return driver.getWindowHandle();
		
	}
	public Set<String> AllWinId() {
		return driver.getWindowHandles();
		
	}
	public Alert SwitchtoAlert() {
		return driver.switchTo().alert();
	}
	public void SwitchToWindow(String address) {
		driver.switchTo().window(address);
		
	}
	public void SwitchToFrame(int index) {
		driver.switchTo().frame(index);
		
	}
	public void SwitchToFrame(String nameorid) {
		driver.switchTo().frame(nameorid);
		
	}
	public void SwitchToFrame(WebElement ref) {
		driver.switchTo().frame(ref);
		
	}
	
	
	

}
