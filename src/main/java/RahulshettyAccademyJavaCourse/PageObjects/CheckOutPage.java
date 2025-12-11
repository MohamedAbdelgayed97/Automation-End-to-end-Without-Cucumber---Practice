package RahulshettyAccademyJavaCourse.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Checkout page.
 * Handles country selection and order submission.
 */
public class CheckOutPage extends AbstractComponent {

	private final WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver; 
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".action__submit")
	private WebElement submit;

	@FindBy(css = "[placeholder='Select Country']")
	private WebElement country;

	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	private WebElement selectCountry;

	private static final By Result = By.cssSelector(".ta-results");

	/**
	 * Selects a country from the autocomplete dropdown.
	 * Types the country name and waits for suggestions to appear, then selects the second option.
	 * 
	 * @param countryName The name of the country to select
	 */
	public void SelectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(Result);
		selectCountry.click();
	}

	/**
	 * Submits the order and navigates to the confirmation page.
	 * 
	 * @return ConfirmationPage page object
	 */
	public ConfirmationPage submitOrder() {
		submit.click();
		return new ConfirmationPage(driver);
	}
}
