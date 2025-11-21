package base;

import drivers.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseMobileTest {

    protected static AndroidDriver driver;

    @BeforeSuite
    public void startSession() {
        driver = DriverFactory.getMobileDriver();
    }

    @AfterSuite
    public void stopSession() {
        DriverFactory.quitMobileDriver();
    }
}
