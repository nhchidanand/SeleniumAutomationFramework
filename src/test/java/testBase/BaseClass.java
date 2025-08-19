package testBase;

import org.apache.commons.io.FileUtils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import utilities.EnvConfigReader;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.logging.Logger;

public class BaseClass extends EnvConfigReader {

    public static WebDriver driver;
    public static ExtentSparkReporter htmlReporter;
    public static ExtentReports extent;
    public static ExtentTest logger;


//----------------Login and Logout Application----------------------

    @BeforeMethod
    public static void loginApp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(getEnvDetail("applicationUrl"));

    }

    @AfterMethod
    public void tearDownDriver(ITestResult result) {
        driver.quit();
    }

    //----------------Dynamic report creation----------------------
    @BeforeTest
    public static void setExtent() throws IOException {
        String repName = "AutomationTestResult" + ".html";
        htmlReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/Reports/" + repName);
        htmlReporter.loadXMLConfig("html-config.xml");
        extent = new ExtentReports();
// Passing General information
        extent.setSystemInfo("Host name", "Test IP");
        extent.setSystemInfo("user", "AutomationTester");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Testing Type", "Regression Test");
    }

    @AfterTest
    public void reportEnd() {
        extent.flush();

    }

    public static void startLogger(String Message) {
        logger = extent.createTest(Message);
        extent.attachReporter(htmlReporter);

    }

//----------------ScreenShot Validation Part----------------------

    public static void extentScreenshot(String Name) throws Exception {
        String screenshotPath = takeSnapShot(Name);
        logger.addScreenCaptureFromPath(screenshotPath);

    }

    public static String takeSnapShot(String screenshotName) throws Exception {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        String FinalPath = System.getProperty("user.dir") + "/Screenshots/" + screenshotName + dateName + ".png";
        System.out.println(FinalPath);
        FileUtils.copyFile(screenshot, new File(FinalPath));
        return FinalPath;
    }

//----------------Common Methods----------------------

    // Type Method
    public static String type(WebElement loc, String value) throws InterruptedException {
        int attempts = 0;
        while (attempts++ < 3) {

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
                wait.until(ExpectedConditions.elementToBeClickable(loc));
                loc.sendKeys(value);
                break;
            } catch (Exception e) {
                e.printStackTrace();

            }
        }
        return null;

    }

    // Click Method
    public static String click(WebElement button) {
        int attempts = 0;
        while (attempts++ < 3) {

            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
                wait.until(
                        ExpectedConditions.and(ExpectedConditions.elementToBeClickable(button)));
                button.click();
                break;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return null;
    }

    public void selectDropdown(WebElement element, String type, String value) {
        try {
            Select dropdown = new Select(element);

            switch (type.toLowerCase()) {
                case "value":
                    dropdown.selectByValue(value);
                    break;
                case "text":
                    dropdown.selectByVisibleText(value);
                    break;
                case "index":
                    dropdown.selectByIndex(Integer.parseInt(value));
                    break;
                default:
                    System.err.println("Invalid dropdown selection type: " + type);
            }

            System.out.println("Selected from dropdown [" + type + "]: " + value);
        } catch (Exception e) {
            System.err.println("Error selecting from dropdown: " + element);
            e.printStackTrace();
        }
    }

//----------------Dynamic wait for each element----------------------

    // Wait For Element
//    public static String waitForElement(WebElement loc) {
//        int attempts = 0;
//        while (attempts++ < 2) {
//            try {
//                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
//                wait.until(ExpectedConditions.and(
//                        ExpectedConditions.presenceOfElementLocated(loc),
//                        ExpectedConditions.elementToBeClickable(loc),
//                        ExpectedConditions.visibilityOfElementLocated(loc)));
//                break;
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        return null;
//    }

// ----------------Verification/Validation Part----------------------

    public static String verifyByText(WebElement actValue, String expValue) throws IOException {

        String expectedText = getEnvDetail(expValue);
        String actualText = actValue.getText();
        if (actualText.equalsIgnoreCase(expectedText)) {
            Assert.assertTrue(true);
            logger.info("Actual Text :" + actualText + " Passed");
        } else {
            logger.info("Actual Text : " + actualText + " Failed");
            Assert.assertTrue(false);
        }
        return null;
    }

    public static String verifyByTitle(String expValue) throws IOException {

        String expectedText = getEnvDetail(expValue);
        String actualText = driver.getTitle();
        if (actualText.equalsIgnoreCase(expectedText)) {
            Assert.assertTrue(true);
            logger.info("Title of the page :" + actualText + " Passed");
        } else {
            logger.info("Title of the page : " + actualText + " Failed");
            Assert.assertTrue(false);
        }
        return null;
    }

    /*
    browser comments
    launch browser -
    launch app

   interact the browser

   click
   sendKeys
   dropdown
   iframe
   window handling
   alert
   checkbox/ ratio
   shadow root
   scroll -
   javascript
   Action
   Robot class
   screenshot
   report
   Assertion
   wait

   json and xml, Excel
   pdf reader
   API
   database connection
   upload/ download - AutoIt





     */

}
