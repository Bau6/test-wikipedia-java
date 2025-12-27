package com.wikipedia.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AndroidDriver driver;
    private static WebDriverWait wait;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }

    public static WebDriverWait getWait() {
        if (wait == null) {
            getDriver(); // Инициализируем драйвер если нужно
        }
        return wait;
    }

    private static void initializeDriver() {
        try {
            System.out.println("Initializing Appium driver...");

            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName("Android Emulator");

            // Используем установленное приложение Wikipedia
            options.setAppPackage("org.wikipedia");
            options.setAppActivity("org.wikipedia.main.MainActivity");

            // Опции для стабильности
            options.setAutoGrantPermissions(true);
            options.setNoReset(false);

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

            // Настройка ожиданий (новый способ без deprecated методов)
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            System.out.println("Driver initialized successfully");

        } catch (Exception e) {
            System.err.println("Failed to initialize driver: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Driver initialization failed", e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("Driver closed");
            } catch (Exception e) {
                System.err.println("Error closing driver: " + e.getMessage());
            } finally {
                driver = null;
                wait = null;
            }
        }
    }
}