package RahulshettyAccademyJavaCourse.PageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Order Confirmation page.
 * Displays the order confirmation message after successful order submission.
 */
public class ConfirmationPage extends AbstractComponent {

	private final WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".hero-primary")
	private WebElement confirmationMessage;
	
	/**
	 * Retrieves the order confirmation message displayed on the page.
	 * 
	 * @return The confirmation message text
	 */
	public String getConfirmationMessage() {
		return confirmationMessage.getText();
	}
}
