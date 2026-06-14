package com.qa.testData;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

public class LoginPageTest extends TestBase{
	
	private static final String[] var1 = null;
	public static LoginPage loginpage;
	public LoginPageTest()
	{
		super();

	
	}
	
	@BeforeMethod
	public void setUp()
	{
		Intialization();
		
		loginpage=new LoginPage();
	}
	
	@Test
	public void getLoginPageTitleTest() {
		String str=loginpage.getLoginPageTitle();
		Assert.assertEquals(str, "Account Login");
	}
	
	@Test
	public void verifyLoginTest()
	{
		loginpage.doLogin("gauransh1.varshney1@gmail.com", "Abhilasha28");   	
	}
	@Test
	@Parameters({"var1", "var2"})
	public void testsum(int v1, int v2)
	{
		int sum=v1+v2;
		System.out.println(sum);
	}
	
	@DataProvider(name="data-provider")
	public Object[][] dpmethod()
	{
	
		return new Object[][] {{1,2,3},{4,5,6}};
		
	}
	
	@Test (dataProvider="data-provider")
	public void checksum(int a, int b, int c)
	{
		int c1=a+b;
		Assert.assertEquals(c, c1);
		
	}
	@AfterMethod
	public void tearDown()
	{
		driver.close();
	}
	
	
}

