package RahulshettyAccademyJavaCourse.PageObjects;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import RahulshettyAccademyJavaCourse.abstractCommponents.AbstractComponent;

/**
 * Page Object for the Product Catalogue page.
 * Handles product listing, searching, and adding products to cart.
 */
public class ProductCatalogue extends AbstractComponent {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(css = ".mb-3")
    private List<WebElement> products;
    
    @FindBy(css = ".ng-animating")
    private WebElement spinner;
    
    private static final By productsBy = By.cssSelector(".mb-3");
    private static final By addToCart = By.cssSelector(".card-body button:last-of-type");
    private static final By toastMessage = By.cssSelector("#toast-container");
    
    /**
     * Retrieves the list of all products displayed on the page.
     * Waits for products to be visible before returning.
     * 
     * @return List of product WebElements
     */
    public List<WebElement> getProductList() {
        waitForElementToAppear(productsBy);
        return products;
    }
    
    /**
     * Finds a specific product by its name from the product list.
     * 
     * @param productName The exact name of the product to find
     * @return WebElement of the product, or null if not found
     */
    public WebElement getProductByName(String productName) {
        return getProductList().stream()
                .filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Adds a product to the shopping cart.
     * Uses multiple click strategies to handle dynamic UI elements.
     * 
     * @param productName The name of the product to add to cart
     * @throws IllegalArgumentException if the product is not found
     */
    public void addProductToCart(String productName) {
        WebElement prod = getProductByName(productName);
        if (prod == null) {
            throw new IllegalArgumentException("Product not found: " + productName);
        }

        WebElement addToCartButton = prod.findElement(addToCart);

        // Scroll button into view and wait for it to be clickable
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartButton);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

        // Try multiple click strategies for reliability
        boolean clicked = tryClick(addToCartButton);
        if (!clicked) clicked = tryActionsClick(addToCartButton);
        if (!clicked) {
            // JavaScript click as final fallback
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartButton);
        }

        // Wait for confirmation toast and spinner to disappear
        waitForElementToAppear(toastMessage);
        waitForElementToDisappear(spinner);
    }

    /**
     * Attempts a standard Selenium click on the element.
     * 
     * @param element The WebElement to click
     * @return true if click succeeded, false otherwise
     */
    private boolean tryClick(WebElement element) {
        try {
            element.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Attempts to click using Selenium Actions class.
     * Useful when standard click fails due to element overlap or animations.
     * 
     * @param element The WebElement to click
     * @return true if click succeeded, false otherwise
     */
    private boolean tryActionsClick(WebElement element) {
        try {
            Actions actions = new Actions(driver);
            actions.moveToElement(element).pause(Duration.ofMillis(100)).click().perform();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}