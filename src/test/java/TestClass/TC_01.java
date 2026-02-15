package TestClass;

import org.testng.annotations.Test;

import BaseClass.BaseTest;
import PageObjects.HomePage;
import PageObjects.RegisterPage;


public class TC_01 extends BaseTest 
{
	@Test
	
	public void registerpage()
	{
		HomePage hp =new HomePage(driver);
		hp.clickRegister();
	RegisterPage Rp = new RegisterPage(driver);
	Rp.EnterGender();
	Rp.FirstName("Julie");
	Rp.LastName("Lama");
	Rp.EnterEmail("julielama4988@gmail.com");
	Rp.EnterPassword("123456");
	Rp.EnterConfirmPassword("123456");
	Rp.registerbutton();
	
	}		
}
