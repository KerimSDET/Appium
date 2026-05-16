package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URL;

public class SimpleTest extends BaseTest {

    @Override
    public void setUp() {
        try {
            // Appium 2/3 için en güncel seçenek tanımlama yöntemi
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setDeviceName("emulator-5554")
                    .setAutomationName("UiAutomator2")
                    .setAppPackage("com.android.calculator2") // Hesap makinesi paketi
                    .setAppActivity("com.android.calculator2.Calculator")
                    .setNoReset(true);

            // URL sonundaki /wd/hub kaldırıldı
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/" ), options);

        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testAppium() {
        System.out.println("✅ Appium Sunucusuna Başarıyla Bağlanıldı!");
    }
}
