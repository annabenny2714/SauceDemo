package testpkg;

import java.time.Duration;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pagepkg.LoginPage;
import utility.ConfigReader;
import utility.ExcelUtil;
import basepkg.BaseClass;

public class LoginTest  extends BaseClass {

	
	 @Test(priority=1)
	    public void loginTest()
	    {
		 test = extent.createTest("Sauce Demo - Login");
	    	
		 String userID=ConfigReader.getProperty("username");
		 String pswd=ConfigReader.getProperty("password");
		 
	       // lp.setValues("standard_user", "secret_sauce");
		 
		    lp.setValues(userID,pswd);
	        
	        String actualTitle=lp.TitleVerify();
	        Assert.assertTrue(actualTitle.contains("Swag Labs"));
	       
	        lp.loginclick();
	        
	        
	    }
	 
	 @DataProvider(name="loginData")
	 
	 public Object[][] getData() throws Exception{
		 
		 String path ="C:\\Users\\betsy\\Desktop\\DataTest2.xlsx";
				 
				 return ExcelUtil.getTestData(path,"Sheet1");
		 
	 }
	 
	 @Test(priority =0,dataProvider = "loginData")
	 public void validLoginTest(String username,String password)
	 {
		 driver.get("https://www.saucedemo.com"); 
		 test = extent.createTest("Data Driven Test"+username);
		 lp.setValues(username, password);
		 lp.loginclick();
		 System.out.println("Executed for:"+username);
		 
	 }
	 
	 
	} 
	
	
	
	
	
	

