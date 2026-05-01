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

public class CheckOutTest extends BaseClass {
	
	 @Test (priority=1)
	 public void verifyCheckoutText()
	 {
		 test = extent.createTest("Verify Checkout Text");
		 String actualCheckoutText=cop.verifyCheckoutText();
		 Assert.assertTrue(actualCheckoutText.contains("Checkout: Your Information"));

}

	 @Test (priority=2)
	 public void fillForm()
	 {
		 test = extent.createTest("Fill Form");
		 cop.setFormValues();

}
	 
	 @Test (priority=3)
	 public void continueClick()
	 {
		 test = extent.createTest("Continue button Click");
		 cop.Continueclick();

}
	 
	 @Test (priority=4)
	 public void FinishClick()
	 {
		 test = extent.createTest("Finish button Click");
		 cop.Finishclick();

}
}
