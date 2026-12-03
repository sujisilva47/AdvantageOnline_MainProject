package testpkg;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Homepage;

import pagepkg.RegisterPage;

	public class RegisterTest extends Baseclass {
		
		Homepage hp=new Homepage(driver);
        RegisterPage reg=new RegisterPage(driver);
	    
            @Test
	    	public void verifyUserRegistration() throws InterruptedException {

	    	    reg = new RegisterPage(driver);

	    	    test = extent.createTest("Registration Test");

	    	    Thread.sleep(8000);

		        hp.clickCreateAccnt();

//	    	    reg.openRegistration();

	    	    reg.registerUser();

	    	    // Verify registration
	    	    boolean status = reg.verifyRegistration();

	    	    Assert.assertTrue(status, "Registration Failed!");

	    	    System.out.println("Registration Successful!");
	    	    test.pass("Registration Successful!");

	    	    // Sign out
	    	    reg.verifysignout();
	    	    Thread.sleep(2000);

	    	    System.out.println("Signout Successful!");
	    	    test.pass("Signout Successful!");


	        

	    }

	}
	
	


	
	

