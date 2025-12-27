package com.wikipedia.tests;

import org.testng.annotations.Test;

public class SimpleConnectionTest {

    @Test
    public void testConnectionAndSkip() {
        System.out.println("=== Simple Connection Test ===");

        try {
            // Просто создаем MainPage - это вызовет инициализацию драйвера и обработку диалогов
            com.wikipedia.pages.MainPage mainPage = new com.wikipedia.pages.MainPage();

            System.out.println("✓ Appium driver initialized");
            System.out.println("✓ Initial dialogs handled (if any)");

            // Проверяем главный экран
            if (mainPage.isMainScreenDisplayed()) {
                System.out.println("✓ Wikipedia main screen is displayed");
            } else {
                System.out.println("✗ Main screen not displayed");
            }

            // Делаем небольшую паузу для визуальной проверки
            Thread.sleep(400);

            System.out.println("✓ Test completed successfully");

        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Test failed", e);
        }
    }
}