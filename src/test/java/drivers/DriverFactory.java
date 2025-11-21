package drivers;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static AndroidDriver mobileDriver;
    private static WebDriver webDriver;
    private static WebDriverWait wait;

    // ================= MOBILE DRIVER =================
    public static AndroidDriver getMobileDriver() {
        try {
            if (mobileDriver == null) {

                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setCapability("platformName", "Android");
                caps.setCapability("appium:deviceName", "emulator-5554");
                caps.setCapability("appium:automationName", "UiAutomator2");

                // ✅ Placeholder for Buddy Beam APK (to be added later)
                caps.setCapability("appium:app",
                        System.getProperty("user.dir") + "/apps/BuddyBeam.apk");

                caps.setCapability("appium:noReset", false);

                mobileDriver = new AndroidDriver(
                        new URL("http://127.0.0.1:4723/"),
                        caps
                );

                wait = new WebDriverWait(mobileDriver, Duration.ofSeconds(20));

                System.out.println("🚀 Mobile Appium session started");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Mobile Driver", e);
        }
        return mobileDriver;
    }

    public static void quitMobileDriver() {
        if (mobileDriver != null) {
            mobileDriver.quit();
            mobileDriver = null;
            System.out.println("🛑 Mobile Appium session closed");
        }
    }

    // ================= WEB DRIVER =================
    public static WebDriver getWebDriver() {
        if (webDriver == null) {
            WebDriverManager.chromedriver().setup();
            webDriver = new ChromeDriver();
            webDriver.manage().window().maximize();
            System.out.println("🌐 Web browser session started");
        }
        return webDriver;
    }

    public static void quitWebDriver() {
        if (webDriver != null) {
            webDriver.quit();
            webDriver = null;
            System.out.println("🌐 Web browser session closed");
        }
    }

    // ================= WAITS =================
    public static WebDriverWait getWait() {
        return wait;
    }
}
