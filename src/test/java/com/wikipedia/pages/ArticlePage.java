package com.wikipedia.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ArticlePage extends BasePage {

    @AndroidFindBy(id = "org.wikipedia:id/view_page_title_text")
    private WebElement articleTitle;

    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backButton;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_subtitle_text")
    private WebElement articleDescription;

    @AndroidFindBy(id = "org.wikipedia:id/page_contents_container")
    private WebElement contentContainer;

    public String getArticleTitle() {
        System.out.println("Получение заголовка статьи...");

        // Обрабатываем попап при открытии статьи
        handleArticlePopup();

        try {
            System.out.println("Ожидаем видимости заголовка статьи...");
            waitForVisibility(articleTitle);
            System.out.println("Заголовок стал видимым");

            String titleText = getText(articleTitle);
            System.out.println("Заголовок статьи получен: '" + titleText + "'");
            return titleText;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении заголовка: " + e.getMessage());
            System.out.println("Пробуем альтернативные способы поиска заголовка...");

            // Пробуем найти заголовок другими способами
            try {
                // Способ 1: Ищем заголовок по другому селектору
                List<WebElement> titleElements = driver.findElements(By.xpath(
                        "//android.widget.TextView[contains(@resource-id, 'title')]"
                ));
                for (WebElement titleElement : titleElements) {
                    if (titleElement.isDisplayed()) {
                        String altTitle = titleElement.getText();
                        System.out.println("Найден альтернативный заголовок: '" + altTitle + "'");
                        return altTitle;
                    }
                }

                // Способ 2: Ищем любой видимый заголовок
                List<WebElement> allTextViews = driver.findElements(By.xpath("//android.widget.TextView"));
                for (WebElement textView : allTextViews) {
                    if (textView.isDisplayed()) {
                        String text = textView.getText();
                        if (text != null && text.length() > 0 && text.length() < 100) {
                            System.out.println("Найден возможный заголовок: '" + text + "'");
                            return text;
                        }
                    }
                }

            } catch (Exception ex) {
                System.out.println("Не удалось найти заголовок альтернативными способами: " + ex.getMessage());
            }

            return "Title not found";
        }
    }

    /**
     * Обработка попапа на детальной странице статьи
     */
    private void handleArticlePopup() {
        System.out.println("Проверяем наличие попапа на странице статьи...");

        try {
            System.out.println("Ждем 400ms для появления попапа...");
            sleep(400);

            int popupFoundCount = 0;

            // Пробуем разные селекторы для крестика
            String[] closeSelectors = {
                    "//android.widget.ImageView[@content-desc='Close']",
                    "//android.widget.ImageButton[@content-desc='Close']",
                    "//android.widget.Button[@content-desc='Close']",
                    "//*[@content-desc='Close']",
                    "//android.widget.ImageButton[contains(@resource-id, 'close')]",
                    "//android.widget.ImageView[contains(@resource-id, 'close')]"
            };

            System.out.println("Проверяем " + closeSelectors.length + " селекторов для закрытия попапа...");

            for (String selector : closeSelectors) {
                try {
                    List<WebElement> closeButtons = driver.findElements(By.xpath(selector));
                    System.out.println("Селектор '" + selector + "': найдено элементов - " + closeButtons.size());

                    for (WebElement closeButton : closeButtons) {
                        try {
                            if (closeButton.isDisplayed()) {
                                System.out.println("Найден попап! Селектор: " + selector);
                                System.out.println("Нажимаем на кнопку закрытия...");
                                closeButton.click();
                                System.out.println("✓ Попап закрыт");
                                popupFoundCount++;
                                sleep(200);

                                // Проверяем, не появился ли еще один попап
                                sleep(100);
                                for (String retrySelector : closeSelectors) {
                                    try {
                                        List<WebElement> retryButtons = driver.findElements(By.xpath(retrySelector));
                                        for (WebElement retryButton : retryButtons) {
                                            if (retryButton.isDisplayed()) {
                                                System.out.println("Найден дополнительный попап, закрываем...");
                                                retryButton.click();
                                                sleep(100);
                                            }
                                        }
                                    } catch (Exception ex) {
                                        continue;
                                    }
                                }

                                return;
                            }
                        } catch (Exception e) {
                            System.out.println("Элемент не видим для селектора " + selector + ": " + e.getMessage());
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Ошибка при поиске по селектору " + selector + ": " + e.getMessage());
                }
            }

            if (popupFoundCount == 0) {
                System.out.println("Попап не найден или уже закрыт");

                // Дополнительная проверка: возможно попап другой структуры
                try {
                    List<WebElement> anyCloseButtons = driver.findElements(By.xpath(
                            "//*[contains(@text, 'Close') or contains(@content-desc, 'close') or contains(@content-desc, 'Закрыть')]"
                    ));
                    System.out.println("Дополнительная проверка: найдено элементов с текстом 'Close' - " + anyCloseButtons.size());
                } catch (Exception e) {
                    System.out.println("Дополнительная проверка не удалась: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Ошибка при проверке попапа: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void navigateBack() {
        System.out.println("Возвращаемся со страницы статьи...");
        try {
            System.out.println("Ищем кнопку 'Navigate up' (стрелка назад)...");
            waitForVisibility(backButton);
            System.out.println("Кнопка назад найдена, нажимаем...");
            click(backButton);
            System.out.println("✓ Кнопка назад нажата");
            sleep(500);
            System.out.println("Ожидание завершено");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при возврате: " + e.getMessage());
            System.out.println("Пробуем альтернативный способ возврата...");

            try {
                // Пробуем нажать системную кнопку назад
                driver.navigate().back();
                System.out.println("✓ Системный возврат выполнен");
                sleep(500);
            } catch (Exception ex) {
                System.out.println("❌ Системный возврат тоже не удался: " + ex.getMessage());
                throw e;
            }
        }
    }

    public void scrollToElementWithText(String text) {
        System.out.println("Прокручиваем статью к элементу с текстом: '" + text + "'");

        String uiAutomatorText = String.format(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"%s\"))",
                text
        );

        try {
            System.out.println("Выполняем прокрутку с UiAutomator: " + uiAutomatorText);
            driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorText));
            System.out.println("✓ Прокрутка выполнена");
            sleep(200);
        } catch (Exception e) {
            System.out.println("❌ Элемент с текстом '" + text + "' не найден при прокрутке: " + e.getMessage());

            // Пробуем альтернативный способ прокрутки
            try {
                System.out.println("Пробуем альтернативный способ прокрутки...");
                // Простая прокрутка вниз
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"
                ));
                System.out.println("Альтернативная прокрутка выполнена");
                sleep(200);
            } catch (Exception ex) {
                System.out.println("Альтернативная прокрутка тоже не удалась: " + ex.getMessage());
            }
        }
    }

    public boolean isElementWithTextDisplayed(String text) {
        System.out.println("Проверяем наличие элемента с текстом: '" + text + "'");

        try {
            String xpath = String.format("//*[contains(@text, '%s')]", text);
            System.out.println("Ищем по XPath: " + xpath);
            WebElement element = driver.findElement(By.xpath(xpath));
            boolean isDisplayed = isDisplayed(element);
            System.out.println("Элемент " + (isDisplayed ? "найден" : "не найден"));
            return isDisplayed;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при поиске элемента: " + e.getMessage());
            return false;
        }
    }

    public boolean isArticleContentDisplayed() {
        System.out.println("Проверяем, открыта ли статья...");

        try {
            boolean titleVisible = articleTitle.isDisplayed();
            boolean contentVisible = contentContainer.isDisplayed();
            boolean descriptionVisible = false;

            try {
                descriptionVisible = articleDescription.isDisplayed();
            } catch (Exception e) {
                // description не обязателен
            }

            System.out.println("Заголовок виден: " + titleVisible);
            System.out.println("Контейнер контента виден: " + contentVisible);
            System.out.println("Описание видно: " + descriptionVisible);

            boolean result = titleVisible || contentVisible || descriptionVisible;
            System.out.println("Статья открыта: " + result);
            return result;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при проверке открытия статьи: " + e.getMessage());

            // Пробуем альтернативную проверку
            try {
                System.out.println("Пробуем альтернативную проверку...");
                List<WebElement> pageElements = driver.findElements(By.xpath(
                        "//*[contains(@resource-id, 'page') or contains(@resource-id, 'article')]"
                ));
                boolean hasPageElements = pageElements.size() > 0;
                System.out.println("Найдено элементов страницы: " + pageElements.size() + ", результат: " + hasPageElements);
                return hasPageElements;
            } catch (Exception ex) {
                System.out.println("Альтернативная проверка тоже не удалась: " + ex.getMessage());
                return false;
            }
        }
    }

    // Дополнительный метод для дебага текущего состояния
    public void debugArticlePage() {
        System.out.println("\n=== ДЕБАГ СТРАНИЦЫ СТАТЬИ ===");

        try {
            System.out.println("Текущая активность: " + driver.currentActivity());

            // Проверяем основные элементы
            System.out.println("\nОсновные элементы статьи:");
            System.out.println("1. Заголовок (by ID): " + (articleTitle.isDisplayed() ? "виден" : "не виден"));
            if (articleTitle.isDisplayed()) {
                System.out.println("   Текст: '" + articleTitle.getText() + "'");
            }

            System.out.println("2. Контейнер контента: " + (contentContainer.isDisplayed() ? "виден" : "не виден"));
            System.out.println("3. Кнопка назад: " + (backButton.isDisplayed() ? "видна" : "не видна"));

            // Ищем все заголовки
            System.out.println("\nВсе видимые заголовки на странице:");
            List<WebElement> allTitles = driver.findElements(By.xpath(
                    "//android.widget.TextView[contains(@resource-id, 'title') or contains(@resource-id, 'header')]"
            ));
            int visibleTitleCount = 0;
            for (WebElement title : allTitles) {
                try {
                    if (title.isDisplayed()) {
                        String text = title.getText();
                        if (text != null && !text.isEmpty()) {
                            System.out.println("  - '" + text + "'");
                            visibleTitleCount++;
                        }
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            System.out.println("Всего видимых заголовков: " + visibleTitleCount);

        } catch (Exception e) {
            System.out.println("Ошибка при дебаге страницы: " + e.getMessage());
        }

        System.out.println("=== КОНЕЦ ДЕБАГА ===\n");
    }
}