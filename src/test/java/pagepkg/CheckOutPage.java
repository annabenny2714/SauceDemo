package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage  {
	WebDriver driver;

	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement CheckoutText;
	
	
	@FindBy(id="first-name")
    WebElement FirstName;
	
	@FindBy(id="last-name")
    WebElement LastName;
	
	@FindBy(id="postal-code")
    WebElement PostalCode;
	
	@FindBy(id="continue")
    WebElement Continue;
	
	
	@FindBy(id="finish")
    WebElement Finish;
	
	 public void SauceDemoCheckoutpage(WebDriver driver)
	    {
	    	this.driver= driver;
	    	PageFactory.initElements(driver, this);
	    }
	
 
	 public String verifyCheckoutText()
	 {
		 return CheckoutText.getText();
	 }
	 
 public void setFormValues()
 {
	 FirstName.clear();
	 FirstName.sendKeys("Anna");
	 LastName.clear();
	 LastName.sendKeys("Benny");
	 PostalCode.clear();
	 PostalCode.sendKeys("67899");
 	
 }
 
 public void Continueclick()
 {
   Continue.click();
 }
 
 public void Finishclick()
 {
   Finish.click();
 }


	
}
