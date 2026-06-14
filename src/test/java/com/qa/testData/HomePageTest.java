package com.qa.testData;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.base.TestBase;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

public class HomePageTest extends TestBase {
	
	HomePage homepage;
	LoginPage loginpage;
	
	public HomePageTest()
	{
		super();
	}
	@BeforeMethod
	public void setUp()
	{
	   Intialization();	
	   loginpage=new LoginPage();
	   homepage=loginpage.doLogin("gauransh1.varshney1@gmail.com", "Abhilasha28");
	}
	@Test
	public void getHomePageTitleTest()
	{
		String title=homepage.getHomePageTitle();
		Assert.assertEquals(title, "My Account");
	}
  @Test
  public void isLogoutLinkExistTest() {
	  
	  boolean a=homepage.isLogoutLinkExist();
      Assert.assertEquals(a, true);
  }
	
  
  @AfterMethod
  public void tearDown()
  {
	driver.close();  
  }
  
  
}
