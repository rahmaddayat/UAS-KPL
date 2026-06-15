package com.uas.kualitas;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class MyDemoAppTest {
    AndroidDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setNoReset(true);
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===================== HELPER METHODS =====================
    
    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
    
    private void openDrawerMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("View menu"))).click();
        sleep(1000);
    }

    /**
     * Menyembunyikan keyboard dengan aman.
     * Mencegah exception jika keyboard sudah tertutup oleh sistem.
     */
    private void hideKeyboardSafe() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {}
    }

    /**
     * Melakukan scroll ke bawah dan mengklik elemen yang dituju.
     * Maksimal percobaan scroll adalah 5 kali.
     */
    private void scrollAndClick(By locator) {
        for (int i = 0; i < 5; i++) {
            try {
                driver.findElement(locator).click();
                return;
            } catch (Exception e) {
                Dimension size = driver.manage().window().getSize();
                int startX = size.width / 2;
                int startY = (int) (size.height * 0.8);
                int endY = (int) (size.height * 0.2);
                
                Sequence swipe = new Sequence(new PointerInput(PointerInput.Kind.TOUCH, "finger"), 1)
                    .addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger").createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                    .addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger").createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger").createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY))
                    .addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger").createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
                
                driver.perform(List.of(swipe));
            }
        }
    }

    // ===================== TEST CASES =====================

    @Test(priority = 0)
    public void testLogin() {
        openDrawerMenu();

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Login Menu Item"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/nameET"))).sendKeys("bob@example.com");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/passwordET")).sendKeys("10203040");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/loginBtn")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/productTV")));

        System.out.println("TC-00: Login Berhasil");
    }

    @Test(priority = 1, dependsOnMethods = "testLogin")
    public void testNavigasiProduk() {
        assert wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/productTV"))).isDisplayed();
        System.out.println("TC-01: Navigasi Produk Berhasil");
    }

    @Test(priority = 2, dependsOnMethods = "testNavigasiProduk")
    public void testAddToCart() {
        driver.findElement(AppiumBy.accessibilityId("Product Image")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("com.saucelabs.mydemoapp.android:id/cartBt"))).click();
        System.out.println("TC-02: Add to Cart Berhasil");
    }

    @Test(priority = 3, dependsOnMethods = "testAddToCart")
    public void testCheckout() {
        // 1. Masuk ke Cart & Proceed
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("View cart"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("com.saucelabs.mydemoapp.android:id/cartBt"))).click();
        
        // 2. Isi Form Alamat (Bagian Atas)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/fullNameET"))).sendKeys("Bob Example");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/address1ET")).sendKeys("123 Main St");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/address2ET")).sendKeys("456 Main St");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cityET")).sendKeys("Banda Aceh");
        
        // Menyembunyikan keyboard dengan aman agar elemen bawah tidak tertutup
        hideKeyboardSafe();
        
        // 3. Isi Form Alamat (Bagian Bawah) & Lanjut ke Payment
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/zipET")).sendKeys("23111");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/stateET")).sendKeys("Aceh");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/countryET")).sendKeys("Indonesia");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        
        // 4. Isi Form Pembayaran
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/nameET"))).sendKeys("Bob Example");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cardNumberET")).sendKeys("1123 4567 913");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/expirationDateET")).sendKeys("12/25");
        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/securityCodeET")).sendKeys("123");
        scrollAndClick(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn"));
        
        // 5. Konfirmasi Akhir
        scrollAndClick(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn"));
        scrollAndClick(By.id("com.saucelabs.mydemoapp.android:id/ShoopingBt"));
        
        // 6. Verifikasi Checkout
        assert wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/completeTV"))).isDisplayed();
        System.out.println("TC-03: Checkout Berhasil");
    }

    @Test(priority = 4, dependsOnMethods = "testCheckout")
    public void testLogout() {
        driver.navigate().back();
        driver.findElement(AppiumBy.accessibilityId("View menu")).click();
        driver.findElement(AppiumBy.accessibilityId("Logout Menu Item")).click();
        driver.findElement(By.id("android:id/button1")).click();
        System.out.println("TC-04: Logout Berhasil");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}