package basepkg;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.CartPage;
import pagepkg.CheckOutPage;
import pagepkg.HomePage;
import pagepkg.LoginPage;
import utility.ConfigReader;


public class BaseClass
{
	public static WebDriver driver;
	public CartPage cp;
	public CheckOutPage cop;
	public HomePage hp;
	public LoginPage lp;
	
	public static ExtentSparkReporter reporter;           
    public static ExtentTest test; 
    public static ExtentReports extent;
	
	 @BeforeTest
	    public void setUp()
	 
	    {
		 
		    reporter = new ExtentSparkReporter("./SauceDemoReport/27April.html");
	        reporter.config().setDocumentTitle("Automation Report");
	        reporter.config().setReportName("Functional Test");
	        reporter.config().setTheme(Theme.DARK);

	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	        extent.setSystemInfo("hostname", "localhost");
	        extent.setSystemInfo("os", "windows11");
	        extent.setSystemInfo("testername", "Anna");
	        extent.setSystemInfo("Browser Name", "chrome");
		 
		 
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--incognito"); // for incognito
	        driver = new ChromeDriver(options);
		    driver.manage().window().maximize();
		    driver.get(ConfigReader.getProperty("url"));
	      
	        //driver = new ChromeDriver();
	        //driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
	        


	       
	    }
	
	    
	   @BeforeMethod
	    public void mthd(Method method){
	    
	    	   lp = new LoginPage();
				lp.SauceDemologinpage(driver);
				hp =  new HomePage();
				hp.SauceDemohomepage(driver);
				cp  = new CartPage();
				cp.SauceDemoCartpage(driver);
				cop = new CheckOutPage();
				cop.SauceDemoCheckoutpage(driver);
	    	
	    }
	    
	    
	    @AfterTest
	    public void teardown() {
	        extent.flush();         //  generates report
	        driver.quit();          //  close browser after all tests
	    }

	    @AfterMethod
	    public void browserclose(ITestResult result) throws IOException {

	        if (result.getStatus() == ITestResult.FAILURE) {
	            test.log(Status.FAIL, "Test Failed: " + result.getName());
	            test.log(Status.FAIL, result.getThrowable());

	        } else if (result.getStatus() == ITestResult.SKIP) {
	            test.log(Status.SKIP, "Test Skipped: " + result.getName());

	        } else if (result.getStatus() == ITestResult.SUCCESS) {
	            test.log(Status.PASS, "Test Passed: " + result.getName());
	        }
	    }
}








