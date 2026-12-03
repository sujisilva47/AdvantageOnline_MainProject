package testpkg;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import basepkg.Baseclass;
import basepkg.Reporterclass;
import pagepkg.Productpage;




    	public class ProductTest extends Baseclass {

    	    Productpage pp;

    	    @Test
    	    public void verifyAllProducts() throws InterruptedException, IOException {

    	        pp = new Productpage(driver);

    	        test = extent.createTest("Product Details and Cart Test");

    	        Thread.sleep(5000);

    	        // SPEAKERS

    	        try {

    	            pp.openSpeakers();

    	            Thread.sleep(3000);

    	            pp.printProductDetails("Speakers");

    	            boolean status = pp.addTwoProductsToCart("Speakers");

    	            Assert.assertTrue(status, "Speakers cart failed");

    	            test.pass("Speakers: Two products added successfully");

    	        } catch (Exception e) {

    	            test.fail("Speakers failed: " + e.getMessage());

    	            Reporterclass.screenshotMethod(driver, "SpeakersFailed");

    	            throw e;
    	        }


    	        // TABLETS

    	        try {

    	            driver.get("https://www.advantageonlineshopping.com/#/");

    	            Thread.sleep(3000);

    	            pp.openTablets();

    	            Thread.sleep(3000);

    	            pp.printProductDetails("Tablets");

    	            boolean status = pp.addTwoProductsToCart("Tablets");

    	            Assert.assertTrue(status, "Tablets cart failed");

    	            test.pass("Tablets: Two products added successfully");

    	        } catch (Exception e) {

    	            test.fail("Tablets failed: " + e.getMessage());

    	            Reporterclass.screenshotMethod(driver, "TabletsFailed");

    	            throw e;
    	        }


    	        // LAPTOPS

    	        try {

    	            driver.get("https://www.advantageonlineshopping.com/#/");

    	            Thread.sleep(3000);

    	            pp.openLaptops();

    	            Thread.sleep(3000);

    	            pp.printProductDetails("Laptops");

    	            boolean status = pp.addTwoProductsToCart("Laptops");

    	            Assert.assertTrue(status, "Laptops cart failed");

    	            test.pass("Laptops: Two products added successfully");

    	        } catch (Exception e) {

    	            test.fail("Laptops failed: " + e.getMessage());

    	            Reporterclass.screenshotMethod(driver, "LaptopsFailed");

    	            throw e;
    	        }


    	        // MICE

    	        try {

    	            driver.get("https://www.advantageonlineshopping.com/#/");

    	            Thread.sleep(3000);

    	            pp.openMice();

    	            Thread.sleep(3000);

    	            pp.printProductDetails("Mice");

    	            boolean status = pp.addTwoProductsToCart("Mice");

    	            Assert.assertTrue(status, "Mice cart failed");

    	            test.pass("Mice: Two products added successfully");

    	        } catch (Exception e) {

    	            test.fail("Mice failed: " + e.getMessage());

    	            Reporterclass.screenshotMethod(driver, "MiceFailed");

    	            throw e;
    	        }


    	        // HEADPHONES

    	        try {

    	            driver.get("https://www.advantageonlineshopping.com/#/");

    	            Thread.sleep(3000);

    	            pp.openHeadphones();

    	            Thread.sleep(3000);

    	            pp.printProductDetails("Headphones");

    	            boolean status = pp.addTwoProductsToCart("Headphones");

    	            Assert.assertTrue(status, "Headphones cart failed");

    	            test.pass("Headphones: Two products added successfully");

    	        } catch (Exception e) {

    	            test.fail("Headphones failed: " + e.getMessage());

    	            Reporterclass.screenshotMethod(driver, "HeadphonesFailed");

    	            throw e;
    	        }


    	        // OPEN CART

    	        pp.openCart();

    	        test.pass("Cart page opened successfully");

    	        System.out.println("PRODUCT AUTOMATION COMPLETED");

    	    }
    	}