package testpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class HomeTest extends BaseClass {
	
	
	
	 @Test(priority=1)
	    public void hometest()
	    {
		 test = extent.createTest("Home Test");
	        
	        String actualText=hp.TextVerify();
	        Assert.assertTrue(actualText.contains("Products"));
	        
	        
	 }
	 
	 @Test (priority=2)
	 public void linkcounttest()
	 {
		 test = extent.createTest("Link Count Test");
		 System.out.println("Total no of links = " + hp.linkCount());
			
	 }
	 
	 @Test (priority=3)
	 public void changeFilterTest()
	 {
		 test = extent.createTest("Change Filter low to high");
		 hp.lowtohighprice();
		 
}

	 @Test (priority=4)
	 public void AddtoCartText()
	 {
		 test = extent.createTest("Check Add to cart text ");
		 String actualcartText=hp.AddtoCartText();
	     Assert.assertTrue(actualcartText.contains("Add to cart"));
		 

	 }
	 
	 @Test (priority=5)
	 public void AddtoCartbuttonenabled() throws InterruptedException
	 {
		 test = extent.createTest("Check Add to cart button is enabled");
		 //boolean f = hp.AddtoCartButtonEnabled();
		 //System.out.println("Flag----"+f);
		 Assert.assertTrue(hp.AddtoCartButtonEnabled());
		 
}
	
	 @Test (priority=6)
	 public void AddtoCartbuttonclick()
	 {
		 test = extent.createTest("Click Add to cart button ");
		 hp.Addtocartbutton();
		 

	 }
	 
		
	 @Test(priority=7)
	    public void CartIcon()
	    {
		 test = extent.createTest("Click Cart Icon");
		 hp.AddtoCartIcon();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.urlContains("cart"));
}
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
