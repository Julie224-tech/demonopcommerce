package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import BaseClass.BaseTest;

public class RegisterPage extends BasePage
{
       public RegisterPage(WebDriver driver)
       {
    	   super(driver);
       }
       
       @FindBy(id = "gender-female")
       private WebElement genderClick ;
       
       @FindBy(css= "#FirstName")
       private WebElement FirstNameInput;
       
       @FindBy(xpath = "//input[@id='LastName']")
       private WebElement LastNameInput;
       
       @FindBy(xpath = "//input[@id='Email']")
       private WebElement EmailInput;
       
       @FindBy(css= "#Password")
       private WebElement PasswordInput ;
       
       @FindBy(xpath = "//input[@id='ConfirmPassword']")
       private WebElement ConfirmPasswordInput;
       
       @FindBy(css= "#register-button")
       private WebElement registerbuttonClick;
       
       public void EnterGender()
       {
    	   genderClick.click();
       }
	
       public void FirstName( String FirstName)
       {
    	   FirstNameInput.sendKeys(FirstName); 
       }
       public void LastName( String LastName)
       {
    	   LastNameInput.sendKeys(LastName);
       }
       
       public void EnterEmail(String Email) 
       {
    	   EmailInput.sendKeys(Email);
       }
       
       public void EnterPassword(String Password)
       {
    	   PasswordInput.sendKeys(Password);
       }
       
       public void EnterConfirmPassword(String ConfirmPassword)
       {
    	   ConfirmPasswordInput.sendKeys(ConfirmPassword);
       }
       
       public void registerbutton()
       {
    	   registerbuttonClick.click();
    	   
       }
}
