package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

WebDriver driver;
	
	/*@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
    WebElement CartIcon;
	*/
   


	@FindBy(id="remove-sauce-labs-onesie")
    WebElement removebuttontext ;
	
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement CartText;
	
	@FindBy(id="continue-shopping")
    WebElement continueShoppingbutton ;
	     
	@FindBy(id="checkout")
    WebElement CheckOut ;
	
	     
	public void SauceDemoCartpage(WebDriver driver)
    {
    	this.driver= driver;
    	PageFactory.initElements(driver, this);
    }
	
	public String RemoveTextasButton() throws InterruptedException
	  {  
		Thread.sleep(3000);
		
		return removebuttontext.getText(); 
	  }
	public boolean CartTextVerify()
	  {  
		return CartText.isDisplayed(); 
	  }
	public boolean ContinueShoppingButton() throws InterruptedException
	  {  
		Thread.sleep(3000);
		  return continueShoppingbutton.isDisplayed(); 
	  }
	public void CheckOutButton()
	  {
		CheckOut.click();
	  }
}

