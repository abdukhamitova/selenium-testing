package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test
    public void submitTextBoxForm() {

        driver.get("https://demoqa.com/text-box");

        logger.info("Filling text box form");
        test.info("Filling text box form");

        driver.findElement(By.id("userName")).sendKeys("Dinara");
        driver.findElement(By.id("userEmail")).sendKeys("dinara@test.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Astana");

        WebElement submitBtn = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", submitBtn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", submitBtn);

        String output = driver.findElement(By.id("output")).getText();
        Assert.assertTrue(output.contains("Dinara"));

        test.info("Expected: Data displayed");
        test.info("Actual: Data displayed correctly");
    }
}
