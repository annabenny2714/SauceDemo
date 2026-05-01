package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
   

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]")
    WebElement sauceTitle;
	
	 @FindBy(id="user-name")
	    WebElement username;
	    
	 @FindBy(id="password")
	    WebElement Password;
	    
	 @FindBy(id="login-button")
	    WebElement loginbutton;
	
	 public void SauceDemologinpage(WebDriver driver)
	    {
	    	this.driver= driver;
	    	PageFactory.initElements(driver, this);
	    }
	
    public String TitleVerify()
    {
        return sauceTitle.getText();
    }
    
    public void setValues(String Sdusername,String Sdpswd)
    {
    	username.clear();
    	username.sendKeys(Sdusername);
    	Password.clear();
    	Password.sendKeys(Sdpswd);
    	
    }
    
    public void loginclick()
    {
      loginbutton.click();
    }

	
	
	}

	


    


	

	
	
	
	
	

