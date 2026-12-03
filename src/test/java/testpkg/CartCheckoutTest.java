
package testpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import basepkg.Reporterclass;
import pagepkg.CartCheckoutPage;

public class CartCheckoutTest extends Baseclass {

    CartCheckoutPage cp;

    @Test
    public void verifyCartAndCheckout() throws IOException {

        test = extent.createTest("Cart and Checkout Test");

        try {

            cp = new CartCheckoutPage(driver);

            // Step 1: Open cart
            cp.openCart();

            test.info("Cart page opened successfully");

            // Step 2: Print cart details
            int productCount = cp.printCartDetails();

            Assert.assertTrue(
                    productCount > 0,
                    "Cart is empty");

            test.pass("Products are displayed in cart");

            // Step 3: Checkout
            cp.clickCheckout();

            test.info("Clicked Checkout button");

            // Step 4: Verify payment page
            Assert.assertTrue(
                    cp.verifyPaymentPage(),
                    "Payment page is not displayed");

            test.pass("Order Payment page displayed");

            // Step 5: Select MasterCard
            cp.selectMasterCard();

            test.pass("MasterCard selected");

            // Step 6: Enter payment details
            cp.enterCardDetails();

            cp.selectExpiryDate("12", "2028");

            test.pass("Payment details entered");

            // Step 7: Click Pay Now
            cp.clickPayNow();

            test.info("Clicked Pay Now");

            // Step 8: Verify confirmation
            Assert.assertTrue(
                    cp.verifyOrderConfirmation(),
                    "Order confirmation not displayed");

            test.pass("Order placed successfully");

        } catch (Exception | AssertionError e) {

            test.fail("Cart and Checkout Test Failed: " + e.getMessage());

            String path = Reporterclass.screenshotMethod(
                    driver,
                    "CartCheckoutFailure");

            test.addScreenCaptureFromPath(path);

            throw e;
        }
    }
}