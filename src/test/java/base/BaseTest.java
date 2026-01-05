package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import utils.ExtentManager;

import java.awt.Desktop;
import java.io.File;

public class BaseTest {

    public static WebDriver driver;
    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getExtentReports();

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void beforeEachTest() {
        driver.get("https://example.com"); // 🔁 Replace with your actual test URL
    }

    @AfterSuite
    public void afterSuite() {
        if (driver != null) {
            driver.quit();
        }

        extent.flush();

        // ✅ Auto-open report
        try {
            File reportFile = new File("test-output/ExtentReport.html");
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(reportFile.toURI());
            }
        } catch (Exception e) {
            System.err.println("Failed to open the report automatically.");
            e.printStackTrace();
        }
    }
}
