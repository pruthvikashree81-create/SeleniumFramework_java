package base;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import uilites.DriverFactory;

public class hooks {

    private WebDriver driver;

    @Before
    public void setUp() {
        // Initialize driver and open the base URL (from config.properties)
        driver = DriverFactory.initDriver();
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
