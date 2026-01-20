package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
	private WebElement user_role;
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")   
	private WebElement emp_name;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	private WebElement status;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
	private WebElement password;
	
	@FindBy(xpath = "((//input[@class='oxd-input oxd-input--active'])[4]")
	private WebElement confirm_password;
	
	@FindBy(xpath = "//button[text()=' Save ']")
	private WebElement save;
	
	
	
	public AdminPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	
	public WebElement add() {
		return add;
	}
	
	public WebElement user_role() {
		return user_role;
	}
	
	public WebElement emp_name() {
		return emp_name;
	}
	
	public WebElement status() {
		return status;
	}
	
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement confirm_password() {
		return confirm_password;
	}
	
	public WebElement save() {
		return save;
	}
	
	
	
	
	
	
	
	
}
