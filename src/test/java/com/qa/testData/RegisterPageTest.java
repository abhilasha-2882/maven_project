package com.qa.testData;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.RegisterPage;

public class RegisterPageTest extends TestBase {
	public RegisterPage registerpage;
	public RegisterPageTest() {
		
		super();
		
		
	}

	
	@BeforeMethod
	public void setup()
	{
	
		Intialization();

		registerpage=new RegisterPage();
	
	}
	
	@Test
	public void verifyregistrationUserTest()
	{
		String str=registerpage.registrationUser();
		
		Assert.assertEquals(str, "Your Account Has Been Created!");
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
}
