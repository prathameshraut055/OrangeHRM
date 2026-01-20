package AdminModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.base.HomePageBase;
import com.crm.fileutility.ReadFromExcel;
import com.crm.javauitlity.GenerateDynamicData;
import com.crm.pom.AdminPom;
import com.crm.pom.HomePage;

public class Admin extends HomePageBase{

	@Test
	public void tc_0020() throws InterruptedException, EncryptedDocumentException, IOException {
		
		HomePage home = new HomePage(driver);
		home.admin().click();
		
		AdminPom admin = new AdminPom(driver);
		admin.add().click();
		
		Actions act = new Actions(driver);
		
		act.click(admin.user_role()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		String password = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\CreateAccount.xlsx","Sheet1", 1, 2);
		admin.password().sendKeys(password);
		
		String empName = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\CreateAccount.xlsx","Sheet1", 1, 3);
		admin.emp_name().sendKeys(empName);
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		
		String username = GenerateDynamicData.dynamicName(ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\CreateAccount.xlsx","Sheet1", 1, 4));
		admin.username().sendKeys(username);
		
		admin.confirm_password().sendKeys(password);
		
		admin.save().click();
		
		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='"+username+"'"));
		assertTrue(adminUser.size()>0, "Admin is not created");
		Reporter.log("Admin is created successfully.....",true);
		
		
	}
}
