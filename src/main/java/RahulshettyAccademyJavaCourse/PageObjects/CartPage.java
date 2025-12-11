package RahulshettyAccademyJavaCourse.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Shopping Cart page.
 * Handles cart operations like verifying products and proceeding to checkout.
 */
public class CartPage extends AbstractComponent {

	private final WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver; 
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	private List<WebElement> cartProducts;

	@FindBy(css = ".totalRow button")
	private WebElement CheckOutEle;

	/**
	 * Verifies if a specific product is present in the cart.
	 * 
	 * @param productName The name of the product to verify (case-insensitive)
	 * @return true if product is found in cart, false otherwise
	 */
	public boolean verifyProductDisplay(String productName) {
		return cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
	}

	/**
	 * Clicks the checkout button and navigates to the checkout page.
	 * 
	 * @return CheckOutPage page object
	 */
	public CheckOutPage GoToCheckOut() {
		CheckOutEle.click();
		return new CheckOutPage(driver);
	}
}
