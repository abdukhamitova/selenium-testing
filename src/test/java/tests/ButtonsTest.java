package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @Test
    public void clickAllButtonsTest() {

        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);

        logger.info("Clicking double click and single click buttons");
        test.info("Clicking double click and single click buttons");

        // 1. Double Click
        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        actions.doubleClick(doubleClickBtn).perform();

        String doubleClickMessage =
                driver.findElement(By.id("doubleClickMessage")).getText();
        Assert.assertTrue(doubleClickMessage.contains("double click"));

     
        WebElement clickMeBtn =
                driver.findElement(By.xpath("//button[text()='Click Me']"));
        clickMeBtn.click();

        String dynamicClickMessage =
                driver.findElement(By.id("dynamicClickMessage")).getText();
        Assert.assertTrue(dynamicClickMessage.contains("click"));

        test.info("Expected: Appropriate confirmation messages are displayed for each action");
        test.info("Actual: All confirmation messages are displayed correctly");
    }
}
