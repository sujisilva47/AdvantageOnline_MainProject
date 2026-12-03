package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartCheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Cart icon
    @FindBy(id = "menuCart")
    WebElement cartIcon;

    // Cart page
    @FindBy(css = "#shoppingCart table tbody tr")
    List<WebElement> cartRows;

    @FindBy(id = "checkOutButton")
    WebElement checkoutButton;

    // Checkout / Order Payment page
    @FindBy(xpath = "//*[contains(text(),'ORDER PAYMENT')]")
    WebElement orderPaymentHeading;

    // Payment method
    @FindBy(xpath = "//input[@name='masterCredit']")
    WebElement masterCardOption;

    // Card details
    @FindBy(xpath = "//input[contains(@name,'card_number')]")
    WebElement cardNumber;

    @FindBy(xpath = "//input[contains(@name,'cvv')]")
    WebElement cvvNumber;

    @FindBy(xpath = "//input[contains(@name,'cardholder')]")
    WebElement cardHolderName;

    // Pay Now
    @FindBy(xpath = "//button[contains(translate(.,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'PAY NOW')]")
    WebElement payNowButton;

    public CartCheckoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PageFactory.initElements(driver, this);
    }

    // Open cart
    public void openCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("shoppingCart")));
    }

    // Print cart details
    public int printCartDetails() {

        List<WebElement> rows = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("#shoppingCart table tbody tr")));

        int count = 0;

        System.out.println("========== CART DETAILS ==========");

        for (WebElement row : rows) {

            List<WebElement> cells = row.findElements(By.tagName("td"));

            if (cells.size() >= 6) {

                String productName = cells.get(1).getText();
                String quantity = cells.get(4).getText();
                String price = cells.get(5).getText();

                System.out.println("Product Name : " + productName);
                System.out.println("Quantity     : " + quantity);
                System.out.println("Price        : " + price);

                count++;
            }
        }

        System.out.println("Total Products in Cart: " + count);

        return count;
    }

    // Click checkout
    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    // Verify payment page
    public boolean verifyPaymentPage() {

        return wait.until(
                ExpectedConditions.visibilityOf(orderPaymentHeading))
                .isDisplayed();
    }

    // Select MasterCard
    public void selectMasterCard() {

        wait.until(ExpectedConditions.elementToBeClickable(masterCardOption)).click();
    }

    // Enter card details
    public void enterCardDetails() {

        wait.until(ExpectedConditions.visibilityOf(cardNumber))
                .sendKeys("411111111111");

        cvvNumber.sendKeys("123");

        cardHolderName.sendKeys("Test User");
    }

    // Select expiry month and year
    public void selectExpiryDate(String month, String year) {

        List<WebElement> dropdowns =
                driver.findElements(By.xpath("//select"));

        // Verify the actual dropdown order in the browser before using.
        if (dropdowns.size() >= 2) {

            new Select(dropdowns.get(0)).selectByVisibleText(month);

            new Select(dropdowns.get(1)).selectByVisibleText(year);
        }
    }

    // Click Pay Now
    public void clickPayNow() {

        wait.until(ExpectedConditions.elementToBeClickable(payNowButton)).click();
    }

    // Verify order confirmation
    public boolean verifyOrderConfirmation() {

        try {

            WebElement confirmation = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'THANK YOU') or contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SUCCESSFULLY')]")));

            return confirmation.isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }
}
