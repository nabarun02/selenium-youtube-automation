package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }

        @Test(description = "Test Case to check if we are on the correct url and print the message on the About page")
        public void testCase01(){

                Wrappers wrapper = new Wrappers(driver);

                boolean status = false;

                wrapper.navigateToSite();

                String currentUrl = driver.getCurrentUrl();

                Assert.assertTrue(currentUrl.contains("youtube"), "Url doesn't contain youtube.");

                status = wrapper.scrollDownInSectionToElement("//div[contains(@id, 'sections')] ", "//a[@href = 'https://www.youtube.com/about/']");

                Assert.assertTrue(status, "Not redirected to 'About' page.");

                String message = wrapper.getElementMessage("//section[contains(@class, 'content')]");

                System.out.println("Message : " + message);

        }

        @Test(description = "Test case to verify the extreme right movie details on the top selling section of movies page")
        public void testCase02(){

                Wrappers wrapper = new Wrappers(driver);

                boolean status = false;

                wrapper.navigateToSite();

                status = wrapper.clickByXpath("//yt-formatted-string[normalize-space(text()) = 'Movies']");

                Assert.assertTrue(status, "Failed to click on Movies tab!");

                status = wrapper.clickUntilEnd("//span[normalize-space(text()) = 'Top selling']/ancestor::div[contains(@id, 'dismissible')]" +
                                               "//div[contains(@id, 'right-arrow')]//div[contains(@class, 'fill')]");
        
                Assert.assertTrue(status, "Failed to reach the extreme right!");

                String ageLimitSign = wrapper.getElementText("(//span[normalize-space(text()) = 'Top selling']/ancestor::div[contains(@id, 'dismissible')]" +
                                                             "//ytd-grid-movie-renderer[last()]//ytd-badge-supported-renderer//div[contains(@class, 'text')])[2]");

                SoftAssert softAssert = new SoftAssert();

                softAssert.assertTrue(ageLimitSign.equals("A"), "Movie is not marked 'A' for mature!");

                String genre = wrapper.getElementText("//span[normalize-space(text()) = 'Top selling']/ancestor::div[contains(@id, 'dismissible')]" +
                                                       "//ytd-grid-movie-renderer[last()]//span[contains(@class, ' style')]").split("•")[0].trim(); 
                
                List<String> genres = new ArrayList<>(Arrays.asList("Comedy", "Animation", "Drame"));      
                
                softAssert.assertTrue(genres.contains(genre), "The genre of the extreme right movie is not in the defined list!");
        
                softAssert.assertAll();
        
        }

}