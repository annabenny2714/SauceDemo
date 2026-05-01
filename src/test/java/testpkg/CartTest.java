package testpkg;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;

public class CartTest extends BaseClass {
	
	

	 
	 @Test (priority=2)
	 public void verifybuttontext() throws InterruptedException
	 {
		 test = extent.createTest("Verify Button Text");
		 String actualTextCart=cp.RemoveTextasButton();
		 Assert.assertTrue(actualTextCart.contains("Remove"));
			
	 }
	 
	 @Test (priority=1)
	 public void verifyYourCartText()
	 {
		 test = extent.createTest("Verify Your Cart Text Displayed");
		 Assert.assertTrue(cp.CartTextVerify());
		 
}
	 @Test (priority=3)
	 public void verifyContinueSB() throws InterruptedException
	 {
		 test = extent.createTest("Verify Continue Shopping Button Displayed");
		 cp.ContinueShoppingButton();

	 }
	 

	 @Test (priority=4)
	 public void clickCheckout()
	 {
		 
		 test = extent.createTest("Click Checkout");
		 cp.CheckOutButton();
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.urlContains("checkout-step-one"));

	 }
	 
	 
}