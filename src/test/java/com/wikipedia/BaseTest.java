package com.wikipedia;

import com.wikipedia.utils.AppDialogsUtils;
import com.wikipedia.utils.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() {
        System.out.println("=== Wikipedia Android Tests ===");
        System.out.println("Starting test suite...");
        new File("screenshots").mkdirs();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(ITestResult result) {
        System.out.println("\n--- Starting test: " + result.getMethod().getMethodName() + " ---");

        // Инициализируем драйвер
        DriverManager.getDriver();

        // Для теста смены языка - своя обработка диалогов
        if (result.getMethod().getMethodName().toLowerCase().contains("language")) {
            System.out.println("Language test detected - special dialog handling");
            AppDialogsUtils.handleDialogsForLanguageTest(DriverManager.getDriver());
        } else {
            // Для обычных тестов - стандартная обработка
            AppDialogsUtils.handleInitialDialogs(DriverManager.getDriver());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            System.err.println("Test FAILED: " + testName);
            captureScreenshot(testName + "_FAILED");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("Test PASSED: " + testName);
        }

        DriverManager.quitDriver();
        System.out.println("--- Test completed ---\n");
    }

    public void captureScreenshot(String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            if (ts != null) {
                File source = ts.getScreenshotAs(OutputType.FILE);
                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String fileName = screenshotName + "_" + timestamp + ".png";
                File destination = new File("screenshots/" + fileName);
                Files.copy(source.toPath(), destination.toPath());
                System.out.println("Screenshot saved: " + destination.getAbsolutePath());
            }
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }

    protected void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}