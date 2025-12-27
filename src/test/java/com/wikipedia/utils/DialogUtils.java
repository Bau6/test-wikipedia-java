package com.wikipedia.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class DialogUtils {

    public static void handleAllDialogs(AndroidDriver driver) {
        System.out.println("=== Handling all dialogs ===");

        // Даем время для появления диалогов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        handleInitialSkipDialog(driver);
        handleGotItDialog(driver);
        handleLanguageSelectionDialog(driver);
        handlePopupCloseButton(driver);
        handleEditCardLanguages(driver);
        handleGotItTooltip(driver);
    }

    private static void handleInitialSkipDialog(AndroidDriver driver) {
        System.out.println("Looking for initial skip dialog...");

        String[] skipSelectors = {
                "//android.widget.Button[@text='SKIP']",
                "//android.widget.Button[@text='Skip']",
                "//android.widget.Button[@text='ПРОПУСТИТЬ']",
                "//android.widget.Button[@text='Пропустить']",
                "//android.widget.Button[contains(@text, 'SKIP')]",
                "//android.widget.Button[contains(@text, 'Skip')]",
                "//android.widget.Button[@resource-id='org.wikipedia:id/fragment_onboarding_skip_button']",
                "//*[@text='SKIP' and @class='android.widget.Button']",
                "//*[contains(@content-desc, 'Skip')]",
                "//android.widget.Button[contains(@resource-id, 'skip')]"
        };

        clickIfFound(driver, skipSelectors, "Skip button");
    }

    private static void handleGotItDialog(AndroidDriver driver) {
        System.out.println("Looking for 'Got it' dialog...");

        String[] gotItSelectors = {
                "//android.widget.Button[@text='Got it']",
                "//android.widget.Button[@text='GOT IT']",
                "//android.widget.Button[@text='ПОНЯТНО']",
                "//android.widget.Button[contains(@text, 'Got it')]",
                "//android.widget.Button[@resource-id='org.wikipedia:id/view_announcement_action_positive']"
        };

        clickIfFound(driver, gotItSelectors, "'Got it' button");
    }

    private static void handleLanguageSelectionDialog(AndroidDriver driver) {
        System.out.println("Looking for language selection dialog...");

        try {
            // Проверяем, есть ли диалог выбора языка
            WebElement englishOption = driver.findElement(By.xpath(
                    "//android.widget.TextView[@text='ENGLISH'] | " +
                            "//android.widget.TextView[@text='English']"
            ));

            if (englishOption.isDisplayed()) {
                System.out.println("Found language selection dialog, selecting English...");
                englishOption.click();

                // Ждем и нажимаем Continue если есть
                try {
                    Thread.sleep(1000);
                    WebElement continueButton = driver.findElement(By.xpath(
                            "//android.widget.Button[@text='CONTINUE'] | " +
                                    "//android.widget.Button[@text='Continue'] | " +
                                    "//android.widget.Button[@text='ПРОДОЛЖИТЬ']"
                    ));
                    if (continueButton.isDisplayed()) {
                        continueButton.click();
                        System.out.println("Clicked Continue button");
                    }
                } catch (Exception e) {
                    // Continue button not found, that's OK
                }
            }
        } catch (Exception e) {
            // No language selection dialog
        }
    }

    public static void handlePopupCloseButton(AndroidDriver driver) {
        System.out.println("Looking for popup close button (X)...");

        String[] closeSelectors = {
                "//android.widget.ImageButton[@content-desc='Navigate up']",
                "//android.widget.ImageButton[@content-desc='Close']",
                "//android.widget.ImageView[@content-desc='Close']",
                "//android.widget.Button[@content-desc='Close']",
                "//android.widget.ImageButton[contains(@resource-id, 'close')]",
                "//android.widget.ImageView[contains(@resource-id, 'close')]",
                "//android.widget.Button[contains(@resource-id, 'close')]",
                "//android.widget.ImageButton[@clickable='true' and ./*[contains(@content-desc, 'close')]]",
                "//*[@content-desc='Close' and @clickable='true']"
        };

        clickIfFound(driver, closeSelectors, "Popup close button (X)");
    }

    public static void handleEditCardLanguages(AndroidDriver driver) {
        System.out.println("Looking for 'Edit card languages' button...");

        String[] editCardSelectors = {
                "//android.widget.Button[@text='Edit card languages']",
                "//android.widget.Button[@text='EDIT CARD LANGUAGES']",
                "//android.widget.Button[contains(@text, 'Edit card')]",
                "//android.widget.Button[contains(@text, 'edit card')]",
                "//android.widget.Button[@resource-id='org.wikipedia:id/edit_card_languages']",
                "//*[@text='Edit card languages' and @clickable='true']"
        };

        clickIfFound(driver, editCardSelectors, "'Edit card languages' button");
    }

    private static void handleGotItTooltip(AndroidDriver driver) {
        System.out.println("Looking for tooltip 'Got it'...");

        String[] tooltipSelectors = {
                "//android.widget.Button[@text='GOT IT!']",
                "//android.widget.Button[@text='Got it!']",
                "//android.widget.Button[contains(@text, 'GOT IT')]",
                "//android.widget.Button[@resource-id='org.wikipedia:id/tutorial_button']"
        };

        clickIfFound(driver, tooltipSelectors, "Tooltip 'Got it'");
    }

    private static void clickIfFound(AndroidDriver driver, String[] selectors, String elementName) {
        for (String selector : selectors) {
            try {
                List<WebElement> elements = driver.findElements(By.xpath(selector));
                for (WebElement element : elements) {
                    if (element.isDisplayed()) {
                        System.out.println("Found " + elementName + " with selector: " + selector);
                        element.click();
                        System.out.println("✓ Clicked " + elementName);

                        // Даем время диалогу закрыться
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        return;
                    }
                }
            } catch (Exception e) {
                // Игнорируем и пробуем следующий селектор
            }
        }
        System.out.println(elementName + " not found");
    }

    public static void waitAndHandleDialogs(AndroidDriver driver, int seconds) {
        System.out.println("Waiting " + seconds + " seconds for dialogs...");

        try {
            Thread.sleep(seconds * 1000);
            handleAllDialogs(driver);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}