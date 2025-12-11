package tests;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulshettyAccademyJavaCourse.PageObjects.CartPage;
import RahulshettyAccademyJavaCourse.PageObjects.CheckOutPage;
import RahulshettyAccademyJavaCourse.PageObjects.ConfirmationPage;
import RahulshettyAccademyJavaCourse.PageObjects.OrderPage;
import RahulshettyAccademyJavaCourse.PageObjects.ProductCatalogue;
import TestComponent.BaseTest;

/**
 * Test class for order submission functionality.
 * Contains tests for submitting orders and verifying order history.
 */
public class SubmitOrderTest extends BaseTest {
	
	private static final String PRODUCT_NAME = "ZARA COAT 3";

	/**
	 * Tests the complete order submission flow using data-driven approach.
	 * Steps: Login -> Add product to cart -> Verify cart -> Checkout -> Submit order -> Verify confirmation
	 * 
	 * @param input Test data containing email, password, and product name
	 */
	@Test(dataProvider = "getData")
	public void submitOrder(HashMap<String, String> input) {
		// Login and navigate to product catalogue
		ProductCatalogue productCatalogue = landingPage.Login(input.get("email"), input.get("password"));
		
		// Add product to cart
		productCatalogue.addProductToCart(input.get("product"));
		
		// Navigate to cart and verify product is present
		CartPage cartPage = productCatalogue.goToCartPage();
		boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match, "Product should be displayed in cart");
		
		// Proceed to checkout
		CheckOutPage checkoutPage = cartPage.GoToCheckOut();
		checkoutPage.SelectCountry("india");
		
		// Submit order and verify confirmation message
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."),
				"Expected confirmation message not found. Actual: " + confirmMessage);
	}

	/**
	 * Tests order history verification.
	 * Verifies that a previously placed order appears in the order history.
	 * Depends on submitOrder test to ensure an order exists.
	 */
	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.Login("anshika@gmail.com", "Iamking@000");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(PRODUCT_NAME),
				"Product should be displayed in order history");
	}

	/**
	 * Data provider for order submission tests.
	 * Reads test data from JSON file and provides it to test methods.
	 * 
	 * @return Two-dimensional array containing test data sets
	 * @throws IOException if JSON file cannot be read
	 */
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "//src//test//java//data//purchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
}
