package tests;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Pixel 4")
                .setApp("C:\\Users\\Kerim\\IdeaProjects\\Appium\\Apps\\Calculator_8.6.1 (625857114)_APKPure.apk")
                .setNoReset(true);

        //Appium 2/3 standart URL
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(150));

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


}