package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void handleAllAlertsTest() {

        driver.get("https://demoqa.com/alerts");
        logger.info("Сlicking all alerts");
        test.info("Clicking all alerts");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1️⃣ Simple Alert
        driver.findElement(By.id("alertButton")).click();
        Alert simpleAlert = driver.switchTo().alert();
        simpleAlert.accept();

        // 2️⃣ Confirm Alert (JS click to avoid ads)
        js.executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(By.id("confirmButton")));
        js.executeScript("arguments[0].click();",
                driver.findElement(By.id("confirmButton")));

        Alert confirmAlert = driver.switchTo().alert();
        confirmAlert.dismiss();

        String confirmResult =
                driver.findElement(By.id("confirmResult")).getText();
        Assert.assertTrue(confirmResult.contains("Cancel"));

        // 3️⃣ Prompt Alert (JS click to avoid ads)
        js.executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(By.id("promtButton")));
        js.executeScript("arguments[0].click();",
                driver.findElement(By.id("promtButton")));

        Alert promptAlert = driver.switchTo().alert();
        promptAlert.sendKeys("Dinara");
        promptAlert.accept();

        String promptResult =
                driver.findElement(By.id("promptResult")).getText();
        Assert.assertTrue(promptResult.contains("Dinara"));


        test.info("Expected: Alerts appear and can be handled; messages displayed correctly after actions");
        test.info("Actual: Alerts handled successfully; messages displayed as expected");
    }
}
