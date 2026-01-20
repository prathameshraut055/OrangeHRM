package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profile_button;
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pim;
	
	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leave;
	
	@FindBy(xpath = "//span[text()='Recruitment']")
	private WebElement recruitment;
	
	@FindBy(xpath = "//span[text()='My Info']")
	private WebElement my_info;
	
	@FindBy(xpath = "//span[text()='Performance']")
	private WebElement performance;
	
	@FindBy(xpath = "//span[text()='Dashboard']")
	private WebElement dashboard;
	
	@FindBy(xpath = "//span[text()='Directory']")
	private WebElement directory;
	
	@FindBy(xpath = "//span[text()='Maintenance']")
	private WebElement maintenance;
	
	@FindBy(xpath = "//span[text()='Claim']")
	private WebElement claim;
	
	@FindBy(xpath = "//span[text()='Buzz']")
	private WebElement buzz;
	
	///////////////////////////////////////////////////////////////////////////////////
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	///////////////////////////////////////////////////////////////////////////////////
	
	public WebElement admin() {
		return admin;
	}
	
	public WebElement profile_button() {
		return profile_button;
	}
	
	public WebElement logout() {
		return logout;
	}
	
	public WebElement pim() {
		return pim;
	}
	
	public WebElement leave() {
		return leave;
	}
	
	public WebElement recruitment() {
		return recruitment;
	}
	
	public WebElement my_info() {
		return my_info;
	}
	
	public WebElement performance() {
		return performance;
	}
	
	public WebElement dashboard() {
		return dashboard;
	}
	
	public WebElement directory() {
		return directory;
	}
	
	public WebElement maintenance() {
		return maintenance;
	}
	
	public WebElement claim() {
		return claim;
	}
	
	public WebElement buzz() {
		return buzz;
	}
}
