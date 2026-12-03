package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;

   

    // Search Icon
    @FindBy(id="menuSearch")
    WebElement searchIcon;

    // Cart Icon
    @FindBy(id="menuCart")
    WebElement cartIcon;

    // Login Icon
    @FindBy(id="menuUser")
    WebElement loginIcon;

    // Create Account Button
    @FindBy(xpath = "//a[contains(text(),'CREATE NEW ACCOUNT')]")
    WebElement createAccount;

    // Our Products
    @FindBy(xpath = "//*[contains(text(),'OUR PRODUCTS')]")
    WebElement ourProducts;

    // Special Offer
    @FindBy(xpath = "//*[contains(text(),'SPECIAL OFFER')]")
    WebElement specialOffer;

    // Popular Items
    @FindBy(xpath = "//*[contains(text(),'POPULAR ITEMS')]")
    WebElement popularItems;

    // Contact Us
    @FindBy(xpath = "//*[contains(text(),'CONTACT US')]")
    WebElement contactUs;
    
    
    
    public Homepage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // Click Search Icon
    public void clickSearch() {

        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
    }

    // Click Cart Icon
    public void clickCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    // Click Login Icon
    public void clickLogin() {

        wait.until(ExpectedConditions.elementToBeClickable(loginIcon)).click();
    }

    // Click Create Account
    public void clickCreateAccnt() {

        wait.until(ExpectedConditions.elementToBeClickable(createAccount)).click();
    }

    // Click Our Products
    public void clickOurProducts() {

        wait.until(ExpectedConditions.elementToBeClickable(ourProducts)).click();
    }

    // Click Special Offer
    public void clickSpecialOffer() {

        wait.until(ExpectedConditions.elementToBeClickable(specialOffer)).click();
    }

    // Click Popular Items
    public void clickPopularItems() {

        wait.until(ExpectedConditions.elementToBeClickable(popularItems)).click();
    }

    // Click Contact Us
    public void clickContactUs() {

        wait.until(ExpectedConditions.elementToBeClickable(contactUs)).click();
    }


    // Verify Search Icon Displayed
    public boolean isSearchDisplayed() {

        return searchIcon.isDisplayed();
    }

    // Verify Cart Icon Displayed
    public boolean isCartDisplayed() {

        return cartIcon.isDisplayed();
    }

    // Verify Login Icon Displayed
    public boolean isLoginDisplayed() {

        return loginIcon.isDisplayed();
    }

    // Verify Wishlist Icon Displayed
    public boolean isWishlistDisplayed() {

        return driver.findElements(
            org.openqa.selenium.By.id("menuWishList")
        ).size() > 0;
    }

}