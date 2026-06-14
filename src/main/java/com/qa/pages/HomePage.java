package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class HomePage extends TestBase{
	
	@FindBy(xpath="//a[text()='Logout' and @class='list-group-item']")
	WebElement logoutlink;
	
	
	
	public HomePage()
	{
		PageFactory.initElements(driver, this);
	}

	public String getHomePageTitle()
	{
		return driver.getTitle();
	}
	
	public boolean isLogoutLinkExist()
	{
		return logoutlink.isDisplayed();
	}
	
}
