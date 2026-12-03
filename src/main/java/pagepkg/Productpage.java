package pagepkg;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;


public class Productpage {

	    WebDriver driver;
	    WebDriverWait wait;

	    
	    // CATEGORY LOCATORS

	    @FindBy(id = "speakersImg")
	    WebElement speakers;

	    @FindBy(id = "tabletsImg")
	    WebElement tablets;

	    @FindBy(id = "laptopsImg")
	    WebElement laptops;

	    @FindBy(id = "miceImg")
	    WebElement mice;

	    @FindBy(id = "headphonesImg")
	    WebElement headphones;


	    // PRODUCT DETAILS LOCATORS

	    @FindBy(css = "h1.roboto-regular")
	    WebElement productName;

	    @FindBy(css = ".price")
	    WebElement productPrice;

	    @FindBy(css = ".description")
	    WebElement productDescription;

	    // ADD TO CART

	    @FindBy(id = "save_to_cart")
	    WebElement addToCart;

	    // CART

	    @FindBy(id = "shoppingCartLink")
	    WebElement cart;
	    
	    
	    public Productpage(WebDriver driver) {

	        this.driver = driver;

	        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        PageFactory.initElements(driver, this);
	    }

	    // OPEN CATEGORY

	    public void openSpeakers() {
	        wait.until(ExpectedConditions.elementToBeClickable(speakers)).click();
	    }

	    public void openTablets() {
	        wait.until(ExpectedConditions.elementToBeClickable(tablets)).click();
	    }

	    public void openLaptops() {
	        wait.until(ExpectedConditions.elementToBeClickable(laptops)).click();
	    }

	    public void openMice() {
	        wait.until(ExpectedConditions.elementToBeClickable(mice)).click();
	    }

	    public void openHeadphones() {
	        wait.until(ExpectedConditions.elementToBeClickable(headphones)).click();
	    }


	    // GET PRODUCT URLS

	    public List<String> getProductURLs() {

	        List<String> urls = new ArrayList<>();

	        List<WebElement> products = driver.findElements(
	            By.cssSelector("a[href*='#/product/']")
	        );

	        System.out.println("Current URL: " + driver.getCurrentUrl());

	        for (WebElement p : products) {

	            String url = p.getAttribute("href");

	            String text = p.getText();

	            System.out.println("Link Text: " + text);

	            System.out.println("Link URL: " + url);

	            if (url != null && !urls.contains(url)) {

	                urls.add(url);

	            }
	        }

	        System.out.println("Total product URLs: " + urls.size());

	        return urls;
	    }

	    // PRINT PRODUCT DETAILS

	    public void printProductDetails(String category) throws InterruptedException {

	        List<String> urls = getProductURLs();

	        System.out.println("\nCATEGORY: " + category);

	        for (String url : urls) {

	            driver.get(url);

	            wait.until(ExpectedConditions.urlContains("#/product/"));

	            Thread.sleep(3000);

	            System.out.println("\nCurrent Product URL: "
	                    + driver.getCurrentUrl());

	            System.out.println("PAGE TITLE: " + driver.getTitle());

	            System.out.println("PAGE SOURCE CHECK:");

	            List<WebElement> headings =
	                    driver.findElements(By.tagName("h1"));

	            for (WebElement heading : headings) {

	                System.out.println("HEADING: " + heading.getText());

	            }

	            List<WebElement> prices =
	                    driver.findElements(By.cssSelector(".price"));

	            for (WebElement price : prices) {

	                System.out.println("PRICE: " + price.getText());

	            }

	        }
	    }

	    // ADD FIRST TWO PRODUCTS TO CART

	    public boolean addTwoProductsToCart(String category) {

	        try {

	            List<String> urls = getProductURLs();

	            if (urls.size() < 2) {

	                throw new AssertionError(
	                        "Less than two products found in " + category
	                );
	            }

	            for (int i = 0; i < 2; i++) {

	                driver.get(urls.get(i));

	                wait.until(ExpectedConditions.visibilityOf(productName));

	                String name = productName.getText();

	                String price = productPrice.getText();

	                System.out.println("\nAdding Product: " + name);

	                System.out.println("Price: " + price);

	                wait.until(ExpectedConditions.elementToBeClickable(
	                        addToCart
	                )).click();

	                System.out.println("Product added to cart: " + name);

	            }

	            return true;

	        } catch (Exception e) {

	            System.out.println("FAILED: " + e.getMessage());

	            return false;
	        }
	    }


	    // OPEN CART

	    public void openCart() {

	        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();

	    }

	}