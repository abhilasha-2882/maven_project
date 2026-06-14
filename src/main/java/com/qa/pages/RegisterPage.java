package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class RegisterPage extends TestBase{
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement firstname;

	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastname;

	@FindBy(xpath="//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephone;

	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement confirmpassword;
	@FindBy(xpath="//input[@type='radio' and @value='1']")
	WebElement Nradiobutton;
	@FindBy(xpath="//input[@type='radio' and @value='0']")
	WebElement Yradiobutton;
	@FindBy(xpath="//input[@type='checkbox' and @value='1']")
	WebElement checkbox;
	@FindBy(xpath="//input[@type='submit' and @value='Continue']")
	WebElement continuebutton;
	@FindBy(xpath="//h1[contains(text(),'Your Account Has Been Created!')]")
	WebElement headingtext;
	public RegisterPage() {
		
		PageFactory.initElements(driver, this);		
	
	}
	
	public String registrationUser()
	{
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		firstname.sendKeys("abhilasha");
		lastname.sendKeys("varshney");
		email.sendKeys("gauransh1.varshney1@gmail.com");
		telephone.sendKeys("9958388779");
		password.sendKeys("Abhilasha28");
		confirmpassword.sendKeys("Abhilasha28");
		Yradiobutton.click();
		checkbox.click();
		continuebutton.click();
		String successmessage=headingtext.getText();	 
		 return successmessage;
		
	}

	
	
	
}
