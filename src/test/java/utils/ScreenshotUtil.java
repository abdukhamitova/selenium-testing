package utils;

import org.openqa.selenium.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName)
            throws IOException {

        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + testName + ".png";
        Files.copy(src.toPath(), new File(path).toPath());

        return path;
    }
}
