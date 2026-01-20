package com.crm.base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.fileutility.ReadFromProperty;
import com.crm.pom.HomePage;
import com.crm.pom.Login;

public class HomePageBase {

	public static WebDriver driver;        
	
	
	@BeforeClass
	public void preCondition () throws InterruptedException, IOException {			
		
		String browser = ReadFromProperty.readProperty("browser");
		String url = ReadFromProperty.readProperty("url");
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		Thread.sleep(2000);
	}
	
	@BeforeMethod
	public void login() throws InterruptedException, IOException {
		
		String username = ReadFromProperty.readProperty("username");
		String password= ReadFromProperty.readProperty("password");
		
		Login log = new Login(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.login_button().click();
		
		
	}
	
	
	
//	@AfterMethod
//	public void logout() throws InterruptedException {
//
//		HomePage home = new  HomePage(driver);
//		home.profile_button().click();
//		home.logout().click();
//		
//	}
//	
//	@AfterClass
//	public void postCondition() {
//		
//		driver.quit();
//	}
}
