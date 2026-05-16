package tests.day1_HesapMakinasi;

import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.BaseTest;

public class HesapMakinesiTesti extends BaseTest {

    @Test
    public void HesapMakinesiTesti() {

        //1. sayi olarak 5'e tikla
        driver.findElement(AppiumBy.accessibilityId("5")).click();

        //Artı (+) butonuna tikla
        driver.findElement(AppiumBy.accessibilityId("plus")).click();

        //2. sayi olarak 8'e tikla
        driver.findElement(AppiumBy.accessibilityId("8")).click();

        //Eşittir (=) işaretine tikla
        driver.findElement(AppiumBy.accessibilityId("equals")).click();

        //Sonucu doğrula

        String sonuc = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();;
        Assert.assertEquals(sonuc,"13", "Toplam Sonucu Hatalı!");

    }

}
