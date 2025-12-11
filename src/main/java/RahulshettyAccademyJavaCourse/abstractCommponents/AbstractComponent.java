package RahulshettyAccademyJavaCourse.abstractCommponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RahulshettyAccademyJavaCourse.PageObjects.CartPage;
import RahulshettyAccademyJavaCourse.PageObjects.OrderPage;

/**
 * Abstract base class for all Page Objects.
 * Provides common functionality like waiting, navigation, and element interaction.
 * All page objects should extend this class to inherit shared behavior.
 */
public class AbstractComponent {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.wait.pollingEvery(Duration.ofMillis(500));
    }

    @FindBy(css = "[routerlink*='cart']")
    private WebElement cartHeader;

    @FindBy(css = "[routerlink*='myorders']")
    private WebElement orderHeader;

    /**
     * Waits for an element to be visible on the page using a locator.
     * 
     * @param findBy The By locator to find the element
     */
    public void waitForElementToAppear(By findBy) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    /**
     * Waits for a WebElement to become visible on the page.
     * 
     * @param element The WebElement to wait for
     */
    public void waitForWebElementToAppear(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits for an element to become clickable.
     * 
     * @param element The WebElement to wait for
     */
    public void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Navigates to the shopping cart page.
     * Scrolls to top first to ensure header is visible.
     * 
     * @return CartPage page object
     */
    public CartPage goToCartPage() {
        scrollToTop();
        clickWithWait(cartHeader);
        return new CartPage(driver);
    }

    /**
     * Navigates to the order history page.
     * Scrolls to top first to ensure header is visible.
     * 
     * @return OrderPage page object
     */
    public OrderPage goToOrdersPage() {
        scrollToTop();
        clickWithWait(orderHeader);
        return new OrderPage(driver);
    }

    /**
     * Scrolls the page to the top.
     * Useful before clicking header navigation elements.
     */
    private void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    /**
     * Attempts a standard click first, then falls back to JavaScript click if needed.
     * Handles cases where elements may be obscured or not immediately interactable.
     * 
     * @param element The WebElement to click
     */
    protected void clickWithWait(WebElement element) {
        try {
            waitForElementToBeClickable(element);
            element.click();
        } catch (Exception e) {
            // Fallback to JavaScript click if standard click fails
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Waits for an element to disappear from the page.
     * Uses a shorter timeout (10 seconds) for disappearing elements.
     * 
     * @param element The WebElement that should disappear
     */
    public void waitForElementToDisappear(WebElement element) {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        shortWait.until(ExpectedConditions.invisibilityOf(element));
    }
}
