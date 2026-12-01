
package demo;

import java.time.Duration;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {

    private static WebDriver driver;
    private WebDriverWait wait;

    // Constructor: Initialize local Chrome browser
    public TestCases() {

        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(120).setup();

        // Generate ChromeDriver logs
        System.setProperty("webdriver.chrome.logfile", "chromedriver.log");
        System.setProperty("webdriver.chrome.verboseLogging", "true");
        
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        ChromeOptions options = new ChromeOptions();
        options.addArguments(
    "user-data-dir=C:/Selenium/ChromeProfile");

        options.setCapability("goog:loggingPrefs", logs);
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);


        // Launch local Chrome browser
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // Explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }


    // TC01: Verify Stack Overflow Homepage URL
    public void testCase01() {

        System.out.println("Start Test case: testCase01");

        driver.get("https://stackoverflow.com/");

        wait.until(
            ExpectedConditions.urlContains("stackoverflow")
        );

        String actualUrl = driver.getCurrentUrl();

        if (actualUrl.contains("stackoverflow")) {

            System.out.println(
                "Step Pass: Stack Overflow homepage opened successfully."
            );

            System.out.println("Current URL: " + actualUrl);

        } else {

            System.out.println(
                "Step Fail: Stack Overflow homepage not opened."
            );
        }

        System.out.println("End Test case: testCase01");
    }


    // TC02: Search for Python List Comprehension
    public void testCase02() {

        System.out.println("Start Test case: testCase02");

        // Navigate to Stack Overflow
        driver.get("https://stackoverflow.com/");

        // Locate search box
        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.name("q")
            )
        );

        // Enter search keyword
        searchBox.clear();

        searchBox.sendKeys("Python list comprehension");

        System.out.println("Search keyword entered successfully.");

        // Submit search
        searchBox.sendKeys(Keys.ENTER);

        // Check for CAPTCHA
        if (driver.getCurrentUrl().contains("nocaptcha")) {

            System.out.println(
                "CAPTCHA detected. Please complete verification manually in the browser."
            );

            new WebDriverWait(driver, Duration.ofSeconds(120))
                .until(
                    ExpectedConditions.not(
                        ExpectedConditions.urlContains("nocaptcha")
                    )
                );
        }

        // Wait for search results
        wait.until(
            ExpectedConditions.urlContains("/search")
        );

        System.out.println("Search results page opened.");

        System.out.println(
            "Current URL: " + driver.getCurrentUrl()
        );

        System.out.println("End Test case: testCase02");
    }


    // TC03: Verify Tag Filtering Functionality
    public void testCase03() {

        System.out.println("Start Test case: testCase03");

        // Navigate to Tags page
        driver.get("https://stackoverflow.com/tags");

        // Locate JavaScript tag
        WebElement javascriptTag = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector(
                    "a[title=\"show questions tagged 'javascript'\"]"
                )
            )
        );

        // Read JavaScript tag text
        String tagText = javascriptTag.getText();

        System.out.println("Selected tag: " + tagText);

        if (tagText.equalsIgnoreCase("javascript")) {

            System.out.println(
                "Step Pass: JavaScript tag identified."
            );

        } else {

            System.out.println(
                "Step Fail: Incorrect tag selected."
            );
        }

        // Click JavaScript tag
        javascriptTag.click();

        // Wait for tagged questions page
        wait.until(
            ExpectedConditions.urlContains(
                "/questions/tagged/javascript"
            )
        );

        System.out.println(
            "JavaScript tag filtering completed."
        );

        System.out.println(
            "Current URL: " + driver.getCurrentUrl()
        );

        System.out.println("End Test case: testCase03");
    }


    // TC04: Verify Sorting by Score
    public void testCase04() {

        System.out.println("Start Test case: testCase04");

        // Navigate to JavaScript questions
        driver.get(
            "https://stackoverflow.com/questions/tagged/javascript"
        );

        // Locate More dropdown
        WebElement moreButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='More']")
            )
        );

        // Click More dropdown
        moreButton.click();

        // Locate Score option
        WebElement scoreOption = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector(
                    "a[data-gps-track*=\"SortBy: 'Score'\"]"
                )
            )
        );

        // Click Score option
        scoreOption.click();

        // Wait until Score sorting is applied
        wait.until(
            ExpectedConditions.urlContains("tab=Votes")
        );

        System.out.println(
            "Step Pass: Questions sorted by Score."
        );

        System.out.println(
            "Current URL: " + driver.getCurrentUrl()
        );

        System.out.println("End Test case: testCase04");
    }


    // Close browser after all test cases
    public void endTest() {

        System.out.println("End Test: TestCases");

        if (driver != null) {

            driver.quit();

            driver = null;

            System.out.println("Browser closed successfully!");
        }
    }

}
