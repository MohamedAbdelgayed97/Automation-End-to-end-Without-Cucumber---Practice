package TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import RahulshettyAccademyJavaCourse.PageObjects.LandingPageByGedo;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Base test class that provides common setup and teardown functionality.
 * All test classes should extend this class to inherit driver initialization,
 * application launch, and cleanup methods.
 */
public class BaseTest {

    public WebDriver driver;
    public LandingPageByGedo landingPage;

    /**
     * Initializes the WebDriver based on browser configuration.
     * Browser can be specified via system property (-Dbrowser=chrome) or properties file.
     * Supported browsers: chrome, chrome-headless, edge
     * 
     * @return Initialized WebDriver instance
     * @throws IOException if properties file cannot be read
     * @throws RuntimeException if browser is not supported or EdgeDriver is missing
     */
    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        try (FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "/src/main/java/RahulshettyAccademyJavaCourse/resources/GlobalData.properties")) {
            prop.load(fis);
        }

        // System property takes precedence over properties file
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
                : prop.getProperty("browser");

        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if (browserName.contains("headless")) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440, 900));
        } else if (browserName.equalsIgnoreCase("edge")) {
            String edgePath = System.getProperty("user.dir") + "\\drivers\\msedgedriver.exe";
            File f = new File(edgePath);
            if (!f.exists()) {
                throw new RuntimeException("EdgeDriver not found at: " + edgePath +
                        ". Please place msedgedriver.exe (matching your Edge browser version) in the drivers folder.");
            }
            System.setProperty("webdriver.edge.driver", edgePath);
            driver = new EdgeDriver();
        } else {
            throw new RuntimeException("Browser not supported: " + browserName);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    /**
     * Reads JSON file and converts it to a list of HashMaps.
     * Used for data-driven testing with test data stored in JSON format.
     * 
     * @param filePath Path to the JSON file
     * @return List of HashMaps containing test data
     * @throws IOException if file cannot be read
     */
    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException {
        String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
    }

    /**
     * TestNG BeforeMethod hook that runs before each test method.
     * Initializes the driver, creates landing page object, and navigates to the application.
     * 
     * @return LandingPageByGedo page object for test use
     * @throws IOException if driver initialization fails
     */
    @BeforeMethod(alwaysRun = true)
    public LandingPageByGedo launchApplication() throws IOException {
        driver = initializeDriver();
        landingPage = new LandingPageByGedo(driver);
        landingPage.goTo();
        return landingPage;
    }

    /**
     * Takes a screenshot of the current browser state and saves it to the reports folder.
     * 
     * @param testCaseName Name to use for the screenshot file
     * @param driver WebDriver instance to capture screenshot from
     * @return Absolute path to the saved screenshot file
     * @throws IOException if screenshot cannot be saved
     */
    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
        FileUtils.copyFile(source, file);
        return file.getAbsolutePath();
    }

    /**
     * TestNG AfterMethod hook that runs after each test method.
     * Closes and quits the WebDriver instance to clean up resources.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
