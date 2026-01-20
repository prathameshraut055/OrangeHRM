package PimModule;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.crm.base.HomePageBase;
import com.crm.fileutility.ReadFromExcel;
import com.crm.pom.HomePage;
import com.crm.pom.PimPom;

public class Pim extends HomePageBase{

	
	@Test
	public void tc_001() throws EncryptedDocumentException, IOException {
		
		HomePage home = new HomePage(driver);
		home.pim().click();
		
		PimPom pim = new PimPom(driver);
		pim.add().click();
		
		String firstName = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\Pim.xlsx", "Sheet1", 1, 2);
		pim.firstName().sendKeys(firstName);
		
		String middleName = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\Pim.xlsx", "Sheet1", 1, 3);
		pim.middleName().sendKeys(middleName);
		
		String lastName = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\Pim.xlsx", "Sheet1", 1, 4);
		pim.lastName().sendKeys(lastName);
		
		String emp_id = ReadFromExcel.single("C:\\Automation selenium\\com.crm.OrangeHRM\\src\\test\\resources\\Pim.xlsx", "Sheet1", 1, 5);
		pim.emp_id().sendKeys(emp_id);
		
		pim.save().click();
	}
}
