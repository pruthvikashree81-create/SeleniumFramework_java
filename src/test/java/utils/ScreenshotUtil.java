package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotDir = "test-output/screenshots/";
        String fileName = testName + "_" + timestamp + ".png";
        String fullPath = screenshotDir + fileName;

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            Files.createDirectories(Path.of(screenshotDir));
            Files.copy(src.toPath(), Path.of(fullPath));
        } catch (Exception e) {
            throw new RuntimeException("Failed to capture screenshot", e);
        }

        return fullPath; // ✅ Return relative path for embedding
    }
}
