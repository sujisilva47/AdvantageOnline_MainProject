package testpkg;
import java.io.IOException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import basepkg.Baseclass;
import basepkg.Reporterclass;
import pagepkg.Homepage;
import pagepkg.Loginpage;
import pagepkg.RegisterPage;
import utilitiespkg.ExcelUtil;

public class Logintest extends Baseclass{
	  
	
	 Homepage hp;
     RegisterPage reg;
     Loginpage log;
       

	    @DataProvider(name = "loginData")
	    public Object[][] getData() throws IOException {

	        String path = "C:\\Users\\sujis\\Downloads\\Data2.xlsx";

	        return ExcelUtil.getTestData(path, "sheet1");
	    }

	    @Test(dataProvider = "loginData")
	    public void loginTest(String user, String password)
	            throws IOException, InterruptedException {

	        driver.get("https://www.advantageonlineshopping.com/#/");

	        test = extent.createTest("Login Test - " + user);

	        
	        log = new Loginpage(driver);
//	    
	           
//	           reg.verifysignout();
	           Thread.sleep(3000);
	           log.clicklogin();

	           
	          
	        	   
	           log.setvalues(user, password);

	           Thread.sleep(10000);

	        System.out.println("Executed for: " + user);

//	         Verify login status
	        boolean status = log.isLoginFailed();
	        Thread.sleep(3000);
	        System.out.println(status);
	        

	        if (status) {

	            String screenshotName = "LoginFailed_" + user;

	            Reporterclass.screenshotMethod(driver, screenshotName);

	            test.addScreenCaptureFromPath(
	                    "screenshot\\" + screenshotName + ".png");

	            
	            System.out.println("Login Fail");

	            test.fail("Login failed for: " + user);
//	            Assert.fail("Login failed for: " + user);
	        }
	        else
	        {
	        	test.pass("Login Successfull: " + user);
	        	System.out.println("Login Pass");
	        }
	        }

	    }

    

