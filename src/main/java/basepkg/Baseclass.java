package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;


public class Baseclass {
	
	      public static ExtentReports extent;
	      public static ExtentTest test;
	      public static WebDriver driver;
	      
	      public String url="https://www.advantageonlineshopping.com/#/";
	      
	      @BeforeTest
	      public void browser_launch() throws InterruptedException
	      {
	    	  extent= Reporterclass.sam();
	    	  
	    	  driver=new ChromeDriver();
	    	  
	    	  Thread.sleep(3000);
	    	  driver.get(url);
	    	  driver.manage().window().maximize();
	      }
	      @AfterTest
	      public void teardown()
	      {
	    	  driver.quit();
	    	  extent.flush();
	      }

	}

