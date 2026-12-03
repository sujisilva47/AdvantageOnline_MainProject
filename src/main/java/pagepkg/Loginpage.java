package pagepkg;

import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
         WebDriver driver;
         WebDriverWait wait;
         
         
        
         
         @FindBy(id="menuUser")
         WebElement loginIcon;
         
         @FindBy(name="username")
         WebElement Username;
         
         @FindBy(name="password")
         WebElement Password;
         
         @FindBy(name="remember_me")
         WebElement checkbox;
         
         @FindBy(id="sign_in_btn")
         WebElement signInButton;
         
         @FindBy(id="signInResultMessage")
         WebElement errorMessage;
         
         @FindBy(xpath = "/html/body/login-modal/div/div/div[2]")
         WebElement close;
         
         @FindBy(xpath="//*[@id=\"loginMiniTitle\"]/label[3]")
 	     WebElement signout;
         public Loginpage(WebDriver driver)
         {
        	 this.driver=driver;
        	 PageFactory.initElements(driver, this);
        	 wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       
         
         }
         
         public void clicklogin() throws InterruptedException 
         {
        	 loginIcon.click();
         }
         
         
         public void setvalues(String User,String Pass) throws InterruptedException
         {
        	 Thread.sleep(2000);
             wait.until(ExpectedConditions.visibilityOf(Username));
             Username.clear();
             Username.sendKeys(User);
//             Username.clear();
             Thread.sleep(3000);
             wait.until(ExpectedConditions.visibilityOf(Password));
             Password.clear();
             Password.sendKeys(Pass);
             
//             Password.clear();
             checkbox.click();
        	 Thread.sleep(3000);
        	 signInButton.click();
        	 Thread.sleep(2000);
        	 close.click();
        	 
         }
         public boolean isLoginFailed() {

        
//               WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        	            // Check whether the account menu is displayed
        	     return wait.until(ExpectedConditions.visibilityOf(errorMessage)).isDisplayed();
        	     
        	            
        	    }
         
         public void clickSignin()
         {
        	 signInButton.click();
         }


}