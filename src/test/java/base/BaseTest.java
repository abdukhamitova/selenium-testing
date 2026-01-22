package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utils.ExtentManager;
import utils.LoggerUtil;
import utils.ScreenshotUtil;

import java.io.IOException;
import java.lang.reflect.Method;


public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    protected Logger logger;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getExtent();
    }

    @BeforeMethod
    public void setUp(Method method) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com");

        logger = LoggerUtil.getLogger(this.getClass());
        test = extent.createTest(method.getName());

        logger.info("Test Started: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {

        if (result.getStatus() == ITestResult.FAILURE) {
            String path = ScreenshotUtil.takeScreenshot(driver, result.getName());
            test.fail(result.getThrowable())
                .addScreenCaptureFromPath(path);
            logger.error("Test Failed");
        } else {
            test.pass("Test Passed");
            logger.info("Test Passed");
        }

        driver.quit();
        logger.info("Browser Closed");
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}
