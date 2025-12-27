package com.wikipedia.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AppDialogsUtils {

    /**
     * Обработка начальных диалогов для ОБЫЧНЫХ тестов (не смены языка)
     */
    public static void handleInitialDialogs(AndroidDriver driver) {
        System.out.println("Handling initial dialogs (Skip, Got it)...");

        try {
            sleep(2000);
            handleSkipDialog(driver);
            handleGotItDialog(driver);
        } catch (Exception e) {
            System.err.println("Error handling initial dialogs: " + e.getMessage());
        }
    }

    /**
     * Обработка начальных диалогов для теста СМЕНЫ ЯЗЫКА
     * (пропускаем Skip, пока не добавим язык)
     */
    public static void handleDialogsForLanguageTest(AndroidDriver driver) {
        System.out.println("Handling dialogs for language test...");

        try {
            sleep(2000);
            // В тесте смены языка НЕ нажимаем Skip сразу
            // Сначала добавим язык, потом Skip
        } catch (Exception e) {
            System.err.println("Error handling dialogs for language test: " + e.getMessage());
        }
    }

    /**
     * Нажать Skip после добавления языка
     */
    public static void clickSkipAfterLanguageAdded(AndroidDriver driver) {
        System.out.println("Clicking Skip after language added...");
        handleSkipDialog(driver);
    }

    private static void handleSkipDialog(AndroidDriver driver) {
        String[] skipSelectors = {
                "//android.widget.Button[@text='SKIP']",
                "//android.widget.Button[@text='Skip']",
                "//android.widget.Button[@text='ПРОПУСТИТЬ']",
                "//android.widget.Button[@text='Пропустить']",
                "//android.widget.Button[contains(@text, 'SKIP')]",
                "//android.widget.Button[@resource-id='org.wikipedia:id/fragment_onboarding_skip_button']"
        };

        clickIfFound(driver, skipSelectors, "Skip button");
    }

    private static void handleGotItDialog(AndroidDriver driver) {
        String[] gotItSelectors = {
                "//android.widget.Button[@text='Got it']",
                "//android.widget.Button[@text='GOT IT']",
                "//android.widget.Button[@text='ПОНЯТНО']",
                "//android.widget.Button[@resource-id='org.wikipedia:id/view_announcement_action_positive']"
        };

        clickIfFound(driver, gotItSelectors, "'Got it' button");
    }

    private static void clickIfFound(AndroidDriver driver, String[] selectors, String elementName) {
        for (String selector : selectors) {
            try {
                List<WebElement> elements = driver.findElements(By.xpath(selector));
                for (WebElement element : elements) {
                    if (element.isDisplayed()) {
                        System.out.println("Found " + elementName + ": " + selector);
                        element.click();
                        System.out.println("✓ Clicked " + elementName);
                        sleep(1000);
                        return;
                    }
                }
            } catch (Exception e) {
                continue;
            }
        }
    }

    private static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}