package RahulshettyAccademyJavaCourse.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Landing/Login page.
 * Handles user authentication and navigation to the application.
 */
public class LandingPageByGedo extends AbstractComponent{
	
	private final WebDriver driver;
	
	public LandingPageByGedo(WebDriver driver) {
	    super(driver);
	    this.driver = driver;
	    PageFactory.initElements(driver, this);
	}

	@FindBy(id="userEmail")
	private WebElement userEmail;
	
	@FindBy(id="userPassword")
	private WebElement passwordEle;
	
	@FindBy(id="login")
	private WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	private WebElement errorMessage;

	/**
	 * Performs user login with provided credentials.
	 * 
	 * @param UserEmail The email address for login
	 * @param Password The password for login
	 * @return ProductCatalogue page object after successful login
	 */
	public ProductCatalogue Login(String UserEmail, String Password) {
		userEmail.sendKeys(UserEmail);
		passwordEle.sendKeys(Password);
	    waitForElementToBeClickable(submit);
		submit.click();
		return new ProductCatalogue(driver);
	}
	
	/**
	 * Retrieves the error message displayed on failed login attempts.
	 * 
	 * @return The error message text
	 */
	public String getErrorMessage() {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	/**
	 * Navigates to the application landing page.
	 */
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
}
