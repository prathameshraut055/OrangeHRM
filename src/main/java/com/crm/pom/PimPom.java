package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPom {
	
	@FindBy(xpath = "//button[text()=' Add ']")
	private WebElement add;

	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement firstName ;
	
	@FindBy(xpath = "//input[@name='middleName']")
	private WebElement middleName;
	
	@FindBy(xpath = "//input[@name='lastName']")
	private WebElement lastName ;
	
	@FindBy(xpath = "(//input[@class=\"oxd-input oxd-input--active\"])[2]")
	private WebElement emp_id;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement save;
	
	
	//////////////////////////////////////////////////////////////
	public PimPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//////////////////////////////////////////////////////////////
	

	public WebElement add() {
		return add;
	}
	
	
	public WebElement firstName() {
		return firstName;
	}

	public WebElement middleName() {
		return middleName;
	}

	public WebElement lastName() {
		return lastName;
	}

	public WebElement emp_id() {
		return emp_id;
	}

	public WebElement save() {
		return save;
	}
	
	
}
