package pagepkg;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

	public class RegisterPage {

	    WebDriver driver;
	    WebDriverWait wait;

	  
	    

	    // Locating elements using PageFactory

	    @FindBy(id="menuUser")
		WebElement loginIcon;

	    @FindBy(xpath="/html/body/login-modal/div/div/div[3]/a[2]")
	    WebElement creatAccnt;

	    @FindBy(name="usernameRegisterPage")
	    WebElement username;

	    @FindBy(name="emailRegisterPage")
	    WebElement email;

	    @FindBy(name="passwordRegisterPage")
	    WebElement password;

	    @FindBy(name="confirm_passwordRegisterPage")
	    WebElement confirmPassword;

	    @FindBy(name="first_nameRegisterPage")
	    WebElement firstName;

	    @FindBy(name="last_nameRegisterPage")
	    WebElement lastName;

	    @FindBy(name="phone_numberRegisterPage")
	    WebElement phoneNumber;

	    @FindBy(name="countryListboxRegisterPage")
	    WebElement country;

	    @FindBy(name="cityRegisterPage")
	    WebElement city;

	    @FindBy(name="addressRegisterPage")
	    WebElement address;

	    @FindBy(name="state_/_province_/_regionRegisterPage")
	    WebElement state;

	    @FindBy(name="postal_codeRegisterPage")
	    WebElement postalCode;

	    @FindBy(name = "i_agree")
	    WebElement agreeCheckbox;

	    @FindBy(id = "register_btn")
	    WebElement registerButton;

	    @FindBy(id="menuUserLink")
	    WebElement accountName;
	    
	    @FindBy(xpath="//*[@id=\"loginMiniTitle\"]/label[3]")
	    WebElement signout;
	    
	    public RegisterPage(WebDriver driver) {

	        this.driver = driver;

	        PageFactory.initElements(driver, this);

	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    }

	    // Open registration page

	    public void openRegistration() throws InterruptedException {

	    	// Wait for login icon
	        wait.until(ExpectedConditions.visibilityOf(loginIcon));

	        System.out.println("Login icon: " + loginIcon.isDisplayed());

	        Thread.sleep(2000);

	        // Click SVG login icon using JavaScript
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript(
	            "arguments[0].dispatchEvent(new MouseEvent('click'," +
	            "{bubbles:true, cancelable:true, view:window}));",
	            loginIcon
	        );

	        Thread.sleep(2000);

	        // Wait for Create Account
	        wait.until(ExpectedConditions.visibilityOf(creatAccnt));

	        System.out.println("Create Account: " + creatAccnt.isDisplayed());

	        
	    }

	    // Enter registration details

	    public void registerUser() throws InterruptedException {

	         wait.until(ExpectedConditions.visibilityOf(username)).sendKeys("ShijiSuji");
	         Thread.sleep(1000);

	         creatAccnt.click();
	         email.sendKeys("Shiji112@gmail.com");
	         Thread.sleep(1000);

	         wait.until(ExpectedConditions.visibilityOf(password)).sendKeys("Suji@12345");

	         confirmPassword.sendKeys("Suji@12345");
	         Thread.sleep(1000);

	        firstName.sendKeys("Shijilal");
	        Thread.sleep(1000);

	        lastName.sendKeys("Suji");
	        Thread.sleep(1000);

	        phoneNumber.sendKeys("9876543212");
	        Thread.sleep(1000);
	       
	        Select s=new Select(country);
	        s.selectByVisibleText("India");
	        Thread.sleep(2000);

	        city.sendKeys("Trivandrum");
	        Thread.sleep(2000);

	        address.sendKeys("Technopark Road");
	        Thread.sleep(1000);

	        state.sendKeys("Kerala");
	        Thread.sleep(1000);

	        postalCode.sendKeys("695001");
	        Thread.sleep(1000);

	        if (!agreeCheckbox.isSelected()) {

	            agreeCheckbox.click();
	            Thread.sleep(2000);

	        }

	        registerButton.click();
	        Thread.sleep(2000);

	    }

	    // Verify registration

	    public boolean verifyRegistration() {

	        try {

	            wait.until(ExpectedConditions.visibilityOf(accountName));

	            return true;

	        }

	        catch (Exception e) {

	            return false;

	        }
	    }
	        
	        public void verifysignout() throws InterruptedException
	        
	        {
	        	wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
	        	Thread.sleep(2000);
	        	wait.until(ExpectedConditions.elementToBeClickable(signout)).click();
	        }

	    
	}

	
	
	

