package com.wikipedia.tests;

import com.wikipedia.BaseTest;
import com.wikipedia.pages.MainPage;
import com.wikipedia.pages.SettingsPage;
import com.wikipedia.utils.AppDialogsUtils;
import com.wikipedia.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class LanguageChangeTest extends BaseTest {

    @Test(description = "Тест смены языка")
    public void testCompleteLanguageChangeFlow() {
        System.out.println("=== ТЕСТ СМЕНЫ ЯЗЫКА ===");

        MainPage mainPage = new MainPage();
        SettingsPage settingsPage = new SettingsPage();

        sleep(200);

        try {
            // === ШАГ 0: Дебаг - что видно на экране? ===
//            debugScreenElements();
//
//            // === ШАГ 1: Открываем настройки ===
//            System.out.println("\n1. Открываем настройки...");
//            mainPage.openSettings();
//            sleep(2000);
//
//            // Дебаг после открытия настроек
//            debugScreenElements();
//
//            // === ШАГ 2: Открываем Wikipedia languages ===
//            System.out.println("2. Открываем Wikipedia languages...");
//            settingsPage.openWikipediaLanguages();
//            sleep(2000);
//
//            // Дебаг после открытия языков
            debugScreenElements();

            // === ШАГ 3: Нажимаем "Add or edit languages" ===
            System.out.println("3. Нажимаем 'Add or edit languages'...");
            settingsPage.clickAddOrEditLanguages();
            sleep(500);

            // Дебаг после Add or edit languages
            debugScreenElements();

            // === ШАГ 4: Нажимаем "Add language" ===
            System.out.println("4. Нажимаем 'Add language'...");
            settingsPage.clickAddLanguage();
            sleep(500);

            // Дебаг после Add language
            debugScreenElements();

            // === ШАГ 5: Добавляем русский язык ===
            System.out.println("5. Добавляем русский язык...");
            settingsPage.searchLanguage("Russian");
            sleep(500);
            settingsPage.selectLanguage("russian");
            sleep(500);

            // === ШАГ 6: Возвращаемся назад ===
            System.out.println("6. Возвращаемся назад...");
            settingsPage.navigateBack(); // Из списка языков
            sleep(500);

            // === ШАГ 7: Теперь нажимаем Skip ===
            System.out.println("7. Нажимаем Skip...");
            AppDialogsUtils.clickSkipAfterLanguageAdded(DriverManager.getDriver());
            sleep(500);

            // === ШАГ 8: Снова открываем настройки ===
            System.out.println("8. Снова открываем настройки...");
            mainPage.openSettings();
            sleep(500);

            // Дебаг настроек после добавления языка
            debugScreenElements();

            // === ШАГ 9: Обрабатываем "Edit card languages" ===
            System.out.println("9. Обрабатываем 'Edit card languages' popup...");
            settingsPage.handleEditCardLanguagesPopup();
            sleep(500);

            // === ШАГ 10: Возвращаемся на главный экран ===
//            System.out.println("10. Возвращаемся на главный экран...");
//            settingsPage.navigateBack(); // Из настроек
//            sleep(2000);

            // === ШАГ 11: Проверяем главный экран ===
            System.out.println("11. Проверяем главный экран...");
            Assert.assertTrue(mainPage.isMainScreenDisplayed(),
                    "Не вернулись на главный экран");

            // === ШАГ 12: Проверяем поиск ===
            System.out.println("12. Проверяем поиск...");
            mainPage.searchFor("Android");
            int resultsCount = mainPage.getSearchResultsCount();
            Assert.assertTrue(resultsCount > 0,
                    "Поиск не работает после смены языка");

            System.out.println("✓ Найдено результатов: " + resultsCount);

            captureScreenshot("language_change_completed");

            System.out.println("\n✅ ТЕСТ ПРОЙДЕН УСПЕШНО!");

        } catch (Exception e) {
            System.err.println("❌ Тест упал с ошибкой: " + e.getMessage());
            e.printStackTrace();
            captureScreenshot("language_change_error");
            throw e;
        }
    }

    private void debugScreenElements() {
        System.out.println("\n=== ДЕБАГ ЭКРАНА ===");

        try {
            // Выводим все видимые TextView
            List<WebElement> textViews = DriverManager.getDriver()
                    .findElements(By.xpath("//android.widget.TextView"));

            System.out.println("Видимые TextView (" + textViews.size() + "):");
            for (WebElement tv : textViews) {
                try {
                    if (tv.isDisplayed()) {
                        String text = tv.getText();
                        if (text != null && !text.isEmpty()) {
                            System.out.println("  - " + text);
                        }
                    }
                } catch (Exception e) {
                    continue;
                }
            }

            // Выводим все видимые Button
            List<WebElement> buttons = DriverManager.getDriver()
                    .findElements(By.xpath("//android.widget.Button"));

            System.out.println("Видимые Button (" + buttons.size() + "):");
            for (WebElement btn : buttons) {
                try {
                    if (btn.isDisplayed()) {
                        String text = btn.getText();
                        if (text != null && !text.isEmpty()) {
                            System.out.println("  - " + text);
                        }
                    }
                } catch (Exception e) {
                    continue;
                }
            }

            System.out.println("=== КОНЕЦ ДЕБАГА ===\n");

        } catch (Exception e) {
            System.out.println("Ошибка при дебаге: " + e.getMessage());
        }
    }
}