package RahulshettyAccademyJavaCourse.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Order History page.
 * Displays previously placed orders and allows verification of order details.
 */
public class OrderPage extends AbstractComponent {
	
	private final WebDriver driver;

	@FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> productNames;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/**
	 * Verifies if a specific product appears in the order history.
	 * 
	 * @param productName The name of the product to verify (case-insensitive)
	 * @return true if product is found in order history, false otherwise
	 */
	public Boolean VerifyOrderDisplay(String productName) {
		return productNames.stream()
				.anyMatch(product -> product.getText().equalsIgnoreCase(productName));
	}
}
