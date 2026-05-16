package tests.day1_HesapMakinasi;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class HesapMak {

    AndroidDriver driver;

    @Test
    public void HesapMak() throws InterruptedException, MalformedURLException {

        //Kullanici gerekli ayarlamaları yapar
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Pixel 4")
                .setPlatformName("Android")
                .setApp("C:\\Users\\Kerim\\IdeaProjects\\Appium\\Apps\\Calculator_8.6.1 (625857114)_APKPure.apk")
   //             .setApp("C:\\Users\\Kerim\\IdeaProjects\\Appium\\Apps\\Apk Bilgisi_2.3.4_apkcombo.com.apk")
                .setAutomationName("UiAutomator2")
                .setPlatformVersion("10.0")
                .setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        //uygulamanın yuklendigini dogrular
        Assert.assertTrue(driver.isAppInstalled("com.google.android.calculator"));

        //Uygulamannn acildigini dogrular
        Assert.assertTrue(driver.findElement(AppiumBy.id("com.google.android.calculator:id/clr")).isDisplayed());


        //400'ün 3 katının  1200 oldugunu dogrula
        driver.findElement(AppiumBy.accessibilityId("4")).click();
        driver.findElement(AppiumBy.accessibilityId("0")).click();
        driver.findElement(AppiumBy.accessibilityId("0")).click();
        driver.findElement(AppiumBy.accessibilityId("multiply")).click();
        driver.findElement(AppiumBy.accessibilityId("3")).click();
        String sonuc = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_preview")).getText();

        int expectedResult = 1200;
        int actualResult = Integer.parseInt(sonuc);


        Assert.assertEquals(actualResult,expectedResult);






    }


}
