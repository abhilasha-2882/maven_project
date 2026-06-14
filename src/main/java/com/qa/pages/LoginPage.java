package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class LoginPage extends TestBase {

	@FindBy(xpath="//input[@id='input-email']")
	WebElement usrname;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement passwrd;
	@FindBy(xpath="//input[@type='submit']")
	WebElement loginbutton;
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public String getLoginPageTitle()
	{
		return driver.getTitle();
	}
	
	public HomePage doLogin(String username, String password)
	{
		usrname.sendKeys(username);
		passwrd.sendKeys(password);
		loginbutton.click();
		 return new HomePage();
	}
	
	
}
