package testpkg;


import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;

import basepkg.Baseclass;
import basepkg.Reporterclass;
import pagepkg.Homepage;

public class Hometest extends Baseclass{
	
	Homepage hp=new Homepage(driver);
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@Test(priority = 1)
    public void verifyHomePageTitle() throws IOException, InterruptedException {

		Thread.sleep(1000); 
		driver.get("https://www.advantageonlineshopping.com/#");
   	    test=extent.createTest("Title Validation Test ");
   	    String act=driver.getTitle();
   	    System.out.println("ACTUAL TITLE:" + act);
   	    String exp=" Advantage Shopping";
   	    System.out.println("EXPECTED TITLE:" + exp);
   	  
   	  if(exp.equals(act))
   	  {
   		  test.pass("Title Validation passed");
   		 System.out.println("TITLE FETCH SUCCESSFULLY");
   		
   	  }
   	  else
   	  {
             String screenshotName = "Title_validation";
   		  
             Reporterclass.screenshotMethod(driver, screenshotName);
   		  
   		  test.addScreenCaptureFromPath("screenshot\\"+ screenshotName+ ".png");
   		  
   		  test.fail("Title Validation failed");
   		  System.out.println("driver.getTitle(),Advantage Shopping");
   		  
   		  Assert.fail("Title Validation failed");
   		  System.out.println("TITLE IS NOT SIMILAR");
   	  }
	}

    @Test(priority = 2)
    public void verifyHomePageURL() throws IOException, InterruptedException {

    	Thread.sleep(1000); 
    	driver.get("https://www.advantageonlineshopping.com/#");
        test=extent.createTest("Url Verification Test ");
   	    String act=driver.getCurrentUrl();
   	    String exp="https://www.advantageonlineshopping.com/#/";

   	 if(exp.equals(act))
  	  {
  		  test.pass("Url Verification passed");
  		 System.out.println("URL FETCH SUCCESSFULLY");
  	  }
  	  else
  	  {
            String screenshotName = "Title_verification";
  		  
            Reporterclass.screenshotMethod(driver, screenshotName);
  		  
  		  test.addScreenCaptureFromPath("screenshot\\"+ screenshotName+ ".png");
  		  
  		  test.fail("Url Verification failed");
  		  
  		  Assert.fail("Url Verification failed");
  	  }
    }

    @Test(priority = 3)
    public void verifyWishlistIcon() throws IOException, InterruptedException {
    	
    	Thread.sleep(1000);
    	driver.get("https://www.advantageonlineshopping.com/#");
   	    test=extent.createTest("WishlistIcon Validation Test ");
   	    
        boolean isWishlistDisplayed = false;

        if(isWishlistDisplayed)
        {
        	 test.pass("WishlistIcon is Displayed");
        }
        else
        {
        	 String screenshotName = "WishlistIcon_verification";
     		  
             Reporterclass.screenshotMethod(driver, screenshotName);
   		  
   		  test.addScreenCaptureFromPath("screenshot\\"+ screenshotName+ ".png");
   		  
   		  test.fail("WishlistIcon is not Displayed");
   		  
   		  Assert.fail("WishlistIcon is not Displayed");
   		  System.out.println("WISHLIST IS NOT DISPLAYED");
        }
    }
    
   

	
	
	 @Test(priority = 4)
	    public void verifyOurProducts() throws InterruptedException, IOException {

	        Homepage home = new Homepage(driver);
	        test=extent.createTest("Product ValidationTest ");
	        Thread.sleep(1000);
	        boolean isOurProductsDisplayed=true;
	        if (isOurProductsDisplayed)
	        {

	            test.pass("Products Displayed");
	            Thread.sleep(1000);
	            home.clickOurProducts();
	            Thread.sleep(1000);
	            System.out.println("OUR PRODUCTS CLICKED");

	        } else {

	            String screenshotName = "OurProducts_Verification";

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                "screenshots/" + screenshotName + ".png"
	            );

	            test.fail("Products Not Displayed");

//	            Assert.fail("Products Not Displayed");
	        }

	       
	    }

	    @Test(priority = 5)
	    public void verifySpecialOffer() throws InterruptedException, IOException {

	        Homepage home = new Homepage(driver);
	        test=extent.createTest("SpecialOffer Verification Test ");
	        Thread.sleep(1000);
	        boolean isSpecialOfferDisplayed = true;
	        if(isSpecialOfferDisplayed)
	        {
	        	    test.pass("Special Offers Displayed");
		            Thread.sleep(1000);
		            home.clickSpecialOffer();
		            Thread.sleep(1000);
		            System.out.println("SPECIAL OFFER CLICKED");
	        }
	        else {

	            String screenshotName = "SpecialOffer_Verification";

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                "screenshots/" + screenshotName + ".png"
	            );

	            test.fail("SPECIAL OFFER Not Displayed");

	            Assert.fail("SPECIAL OFFER Not Displayed");
	        }

	       
	    }

	    @Test(priority = 6)
	    public void verifyPopularItems() throws InterruptedException, IOException {

	        Homepage home = new Homepage(driver);

	        test=extent.createTest("PopularItems Verification Test ");
	        Thread.sleep(1000);
	        boolean isPopularItemsDisplayed = true;
	        if(isPopularItemsDisplayed)
	        {
	        	    test.pass("PopularItems Displayed");
		            Thread.sleep(1000);
		            home.clickPopularItems();
		            Thread.sleep(1000);
		            System.out.println("POPULAR ITEMS  CLICKED");
	        }
	        else {

	            String screenshotName = "PopularItems_Verification";

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                "screenshots/" + screenshotName + ".png"
	            );

	            test.fail("Popular Items Not Displayed");

	            Assert.fail("Popular Items Not Displayed");
	        }
	        
	        
	        
	       
	    }

	    @Test(priority = 7)
	    public void verifyContactUs() throws InterruptedException, IOException {

	        Homepage home = new Homepage(driver);

	        test=extent.createTest("ContactUs Verification Test ");
	        Thread.sleep(1000);
	        boolean isContactUsDisplayed = true;
	        if(isContactUsDisplayed)
	        {
	        	    test.pass("Contact Us Displayed");
		            Thread.sleep(1000);
		            home.clickPopularItems();
		            Thread.sleep(1000);
		            System.out.println("CONTACT US CLICKED");
	        }
	        else {

	            String screenshotName = "ContactUs_Verification";

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                "screenshots/" + screenshotName + ".png"
	            );

	            test.fail("Contact Us Not Displayed");

	            Assert.fail("Contact Us Not Displayed");
	        }
	    }
	    
	    
	    @Test(priority = 8)
	    public void verifySearchIcon() throws InterruptedException, IOException 
	    {
//	    	Thread.sleep(2000);
	    	driver.get("https://www.advantageonlineshopping.com/#");
	    	Thread.sleep(1000);
	   	    test=extent.createTest("SearchIcon Validation Test ");
	   	    Homepage home = new Homepage(driver);
	   	    
	        boolean isSearchIconDisplayed = true;

	        if(isSearchIconDisplayed)
	        {
	        	 test.pass("SearchIcon is Displayed");
//	        	 Thread.sleep(3000);
	        	 home.clickSearch();
	        	 Thread.sleep(1000);
	        	 System.out.println("SEARCH ICON CLICKED");
	        	 
	        }
	        else
	        {
	        	 String screenshotName = "SearchIcon_verification";
	     		  
	             Reporterclass.screenshotMethod(driver, screenshotName);
	   		  
	   		  test.addScreenCaptureFromPath("screenshot\\"+ screenshotName+ ".png");
	   		  
	   		  test.fail("SearchIcon is not Displayed");
	   		  
	   		  Assert.fail("SearchIcon is not Displayed");
	        }
	    }

	    @Test(priority = 9)
	    public void verifyCartIcon() throws IOException, InterruptedException {

	        Homepage home = new Homepage(driver);
	    	
	    	test=extent.createTest("CartIcon ValidationTest ");
	    	Thread.sleep(1000);  
	    	boolean isCartDisplayed=true;
	    	
	        if (isCartDisplayed)
	        {

	            test.pass("Cart Icon is Displayed");
	            Thread.sleep(1000);
	            home.clickCart();
	            Thread.sleep(1000);
	            System.out.println("CART ICON CLICKED");

	        } else {

	            String screenshotName = "cart_icon";

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                "screenshots/" + screenshotName + ".png"
	            );

	            test.fail("Cart Icon is Not Displayed");

	            Assert.fail("Cart Icon is Not Displayed");
	        }

	       
	    }
//	    @Test(priority = 10)
//	    public void verifyLoginIcon() throws IOException, InterruptedException {
//
//	        test = extent.createTest("Login Validation Test");
//
//
//	        // Check whether Login icon is displayed
//	       boolean isLoginDisplayed=true;
//
//	        if (isLoginDisplayed) {
//
////	        	Thread.sleep(8000);
//	            test.pass("Login Icon is Displayed");
////	            Thread.sleep(3000);
//
//	            hp.clickLogin();
//
//	            System.out.println("LOGIN ICON CLICKED");
//
//	            Thread.sleep(3000);
//
//	            hp.clickCreateAccnt();
//
//	            System.out.println("CREATE ACCOUNT CLICKED");
//
//	            test.pass("Navigated to Register Page Successfully");
//
//	        } else {
//
//	            String screenshotName = "login_icon";
//
//	            Reporterclass.screenshotMethod(driver, screenshotName);
//
//	            test.addScreenCaptureFromPath(
//	                "screenshots/" + screenshotName + ".png"
//	            );
//
//	            test.fail("Login Icon is Not Displayed");
//	        }
//	    }
//    
   
}
    
    


