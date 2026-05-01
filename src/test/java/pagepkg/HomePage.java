package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
    WebElement ProductText;
	
	@FindBy(xpath="//*[@id=\"item_2_title_link\"]")
    WebElement item;
	
	
	@FindBy(tagName="a")
	List<WebElement> li;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
    WebElement dropdown;
	 

    /*@FindBy(xpath="//*[@id=\"add-to-cart\"]")
    WebElement AddtoCartbutton;
    */
	
	   @FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-onesie\"]")
    WebElement AddtoCartbutton;
    
	

    @FindBy(className="shopping_cart_link")
    WebElement CartIcon ;
	
	public void SauceDemohomepage(WebDriver driver)
	    {
	    	this.driver= driver;
	    	PageFactory.initElements(driver, this);
	    }
	
 public String TextVerify()
 {
     return ProductText.getText();
 }
	
 public int linkCount()
 {
	  return li.size();
 }
  public void lowtohighprice()
  {  
	  dropdown.click();
	Select price= new Select(dropdown);  
	price.selectByValue("lohi");
  }

  
  public String AddtoCartText()
  {
	return AddtoCartbutton.getText();
  }
  public boolean AddtoCartButtonEnabled() throws InterruptedException
  {
	  Thread.sleep(3000);
	  return AddtoCartbutton.isEnabled();
  }
  public void Addtocartbutton()
  {
	  //item.click();
	  AddtoCartbutton.click();
  }
  
  public void AddtoCartIcon()
  {  
	  CartIcon.click();
  }
  
  
  
  
  
  
  
  
  
  
  
  
  
}
