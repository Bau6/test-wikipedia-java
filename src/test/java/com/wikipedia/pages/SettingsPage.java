package com.wikipedia.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SettingsPage extends BasePage {

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Wikipedia languages']")
    private WebElement wikipediaLanguagesMenuItem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add language']")
    private WebElement addLanguageTextView;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Add language')]")
    private WebElement addLanguageTextViewContains;

    // Добавляем альтернативные селекторы для "Add or edit languages"
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Add or edit languages']")
    private WebElement addOrEditLanguagesButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, 'Add or edit')]")
    private WebElement addOrEditLanguagesButtonContains;

    // Добавляем альтернативные селекторы для "Add language"
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Add language']")
    private WebElement addLanguageButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, 'Add language')]")
    private WebElement addLanguageButtonContains;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='org.wikipedia:id/add_lang_button']")
    private WebElement addLanguageButtonById;

    @AndroidFindBy(id = "org.wikipedia:id/preference_languages_filter")
    private WebElement languageSearchField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='English']")
    private WebElement englishLanguageOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Русский']")
    private WebElement russianLanguageOption;

    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backButton;

    // Добавляем альтернативные селекторы для "Edit card languages"
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Edit card languages']")
    private WebElement editCardLanguagesButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text, 'Edit card')]")
    private WebElement editCardLanguagesButtonContains;

    @AndroidFindBy(id = "android:id/button1") // OK button
    private WebElement okButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    private WebElement okButtonByText;

    public void openWikipediaLanguages() {
        System.out.println("Opening Wikipedia languages settings...");
        clickWithRetry(wikipediaLanguagesMenuItem, "Wikipedia languages menu item");
        sleep(400);
    }

    public void clickAddOrEditLanguages() {
        System.out.println("Clicking 'Add or edit languages'...");

        // Пробуем разные селекторы
        if (clickIfVisible(addOrEditLanguagesButton, "Add or edit languages button (exact text)")) {
            return;
        }

        if (clickIfVisible(addOrEditLanguagesButtonContains, "Add or edit languages button (contains text)")) {
            return;
        }

        // Пробуем найти по любому тексту содержащему "Add or edit"
        List<WebElement> buttons = driver.findElements(By.xpath("//android.widget.Button"));
        for (WebElement button : buttons) {
            try {
                String buttonText = button.getText();
                if (buttonText != null &&
                        (buttonText.equals("Add or edit languages") ||
                                buttonText.contains("Add or edit"))) {
                    System.out.println("Found 'Add or edit languages' button with text: " + buttonText);
                    click(button);
                    sleep(400);
                    return;
                }
            } catch (Exception e) {
                continue;
            }
        }

        throw new RuntimeException("Could not find 'Add or edit languages' button");
    }

    public void clickAddLanguage() {
        System.out.println("Clicking 'Add language'...");

        // Даем время для загрузки
        sleep(400);

        // Пробуем как TextView (дебаг показал, что это TextView!)
        if (clickIfVisible(addLanguageTextView, "Add language (TextView exact)")) {
            return;
        }

        if (clickIfVisible(addLanguageTextViewContains, "Add language (TextView contains)")) {
            return;
        }

        // Пробуем найти среди всех TextView
        List<WebElement> textViews = driver.findElements(By.xpath("//android.widget.TextView"));
        for (WebElement textView : textViews) {
            try {
                String text = textView.getText();
                if (text != null &&
                        (text.equals("Add language") ||
                                text.contains("Add language"))) {
                    System.out.println("Found 'Add language' TextView: " + text);
                    click(textView);
                    sleep(400);
                    return;
                }
            } catch (Exception e) {
                continue;
            }
        }

        // Пробуем найти среди всех кликабельных элементов
        List<WebElement> clickableElements = driver.findElements(By.xpath("//*[@clickable='true']"));
        for (WebElement element : clickableElements) {
            try {
                String elementText = element.getText();
                if (elementText != null && elementText.contains("Add language")) {
                    System.out.println("Found 'Add language' clickable element: " + elementText);
                    click(element);
                    sleep(400);
                    return;
                }
            } catch (Exception e) {
                continue;
            }
        }

        // Пробуем по resource-id (если есть)
        try {
            WebElement addLangById = driver.findElement(By.id("org.wikipedia:id/add_lang_button"));
            if (addLangById.isDisplayed()) {
                click(addLangById);
                System.out.println("Found 'Add language' by ID");
                sleep(400);
                return;
            }
        } catch (Exception e) {
            // ignore
        }

        // Дебаг: выводим все видимые TextView
        System.out.println("Debug - all visible TextViews:");
        for (WebElement textView : textViews) {
            try {
                if (textView.isDisplayed()) {
                    String text = textView.getText();
                    if (text != null && !text.isEmpty()) {
                        System.out.println("  - '" + text + "' (clickable: " + textView.getAttribute("clickable") + ")");
                    }
                }
            } catch (Exception e) {
                continue;
            }
        }

        throw new RuntimeException("Could not find 'Add language' element");
    }

    private boolean clickIfVisible(WebElement element, String elementName) {
        try {
            if (element.isDisplayed()) {
                System.out.println("Found " + elementName);
                click(element);
                sleep(200);
                return true;
            }
        } catch (Exception e) {
            // Element not found or not visible
        }
        return false;
    }

    public void searchLanguage(String language) {
        System.out.println("Searching for language: " + language);

        // Ждем появления поля поиска
        sleep(400);

        if (isDisplayed(languageSearchField)) {
            sendKeys(languageSearchField, language);
            sleep(300);
        } else {
            System.out.println("Language search field not found");
            // Пробуем найти поле поиска другим способом
            try {
                WebElement searchField = driver.findElement(By.xpath(
                        "//android.widget.EditText[contains(@resource-id, 'filter')]"
                ));
                if (searchField.isDisplayed()) {
                    sendKeys(searchField, language);
                    sleep(300);
                }
            } catch (Exception e) {
                System.out.println("Could not find search field: " + e.getMessage());
            }
        }
    }

    public void selectLanguage(String language) {
        System.out.println("Selecting language: " + language);

        // Прокручиваем если нужно
        sleep(400);

        switch (language.toLowerCase()) {
            case "english":
                clickWithRetry(englishLanguageOption, "English language option");
                break;
            case "russian":
                clickWithRetry(russianLanguageOption, "Russian language option");
                break;
            default:
                throw new IllegalArgumentException("Unsupported language: " + language);
        }

        sleep(400);
    }

    private void clickWithRetry(WebElement element, String elementName) {
        int maxRetries = 3;
        for (int i = 1; i <= maxRetries; i++) {
            try {
                System.out.println("Trying to click " + elementName + " (attempt " + i + "/" + maxRetries + ")");
                if (element.isDisplayed()) {
                    click(element);
                    System.out.println("✓ Clicked " + elementName);
                    return;
                }
            } catch (Exception e) {
                System.out.println("Attempt " + i + " failed: " + e.getMessage());
                if (i == maxRetries) {
                    throw e;
                }
                sleep(200);
            }
        }
    }

    public void navigateBack() {
        System.out.println("Navigating back...");
        click(backButton);
        sleep(200);
    }

    public void handleEditCardLanguagesPopup() {
        System.out.println("Handling 'Edit card languages' popup...");

        try {
            // Ждем появления всплывающего окна
            sleep(400);

            // Пробуем найти кнопку разными способами
            boolean found = false;

            if (clickIfVisible(editCardLanguagesButton, "Edit card languages button (exact text)")) {
                found = true;
            } else if (clickIfVisible(editCardLanguagesButtonContains, "Edit card languages button (contains text)")) {
                found = true;
            }

            if (!found) {
                // Ищем среди всех кнопок
                List<WebElement> buttons = driver.findElements(By.xpath("//android.widget.Button"));
                for (WebElement button : buttons) {
                    try {
                        String buttonText = button.getText();
                        if (buttonText != null && buttonText.contains("Edit card")) {
                            System.out.println("Found 'Edit card languages' button: " + buttonText);
                            click(button);
                            found = true;
                            break;
                        }
                    } catch (Exception e) {
                        continue;
                    }
                }
            }

            if (!found) {
                System.out.println("'Edit card languages' button not found in main view");
                // Может быть в snackbar или другом месте
                captureScreenshot("debug_edit_card_not_found");
                return;
            }

            // Ждем появления попапа с чекбоксами
            sleep(500);

            // Снимаем чекбокс English
            uncheckEnglishInPopup();

            // Нажимаем OK
            clickOkButton();

        } catch (Exception e) {
            System.out.println("Error handling edit card languages: " + e.getMessage());
            captureScreenshot("edit_card_error");
        }
    }

    private void uncheckEnglishInPopup() {
        System.out.println("Looking for English checkbox in popup...");

        try {
            sleep(400);

            // Пробуем разные способы найти English чекбокс
            boolean englishUnchecked = false;

            // Способ 1: Ищем связку TextView + CheckBox
            try {
                List<WebElement> englishItems = driver.findElements(By.xpath(
                        "//android.widget.TextView[@text='English']"
                ));

                for (WebElement englishText : englishItems) {
                    if (englishText.isDisplayed()) {
                        System.out.println("Found English text");

                        // Пробуем найти соседний чекбокс
                        try {
                            // Ищем родительский контейнер
                            WebElement parent = englishText.findElement(By.xpath("./.."));

                            // Ищем чекбокс внутри того же контейнера
                            List<WebElement> checkboxes = parent.findElements(By.xpath(".//android.widget.CheckBox"));
                            for (WebElement checkbox : checkboxes) {
                                if (checkbox.isDisplayed()) {
                                    // Проверяем, выбран ли чекбокс
                                    String checked = checkbox.getAttribute("checked");
                                    if (checked != null && checked.equals("true")) {
                                        click(checkbox);
                                        System.out.println("✓ English checkbox unchecked");
                                        englishUnchecked = true;
                                        break;
                                    } else {
                                        System.out.println("English checkbox already unchecked");
                                        englishUnchecked = true;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Could not find checkbox near English text: " + e.getMessage());
                        }

                        if (!englishUnchecked) {
                            // Пробуем просто кликнуть по тексту English
                            click(englishText);
                            System.out.println("Clicked English text directly");
                            englishUnchecked = true;
                        }

                        break;
                    }
                }
            } catch (Exception e) {
                System.out.println("Error with method 1: " + e.getMessage());
            }

            if (!englishUnchecked) {
                // Способ 2: Ищем все чекбоксы и смотрим их контекст
                List<WebElement> allCheckboxes = driver.findElements(By.xpath("//android.widget.CheckBox"));
                for (WebElement checkbox : allCheckboxes) {
                    try {
                        if (checkbox.isDisplayed()) {
                            // Пробуем найти текст рядом
                            WebElement parent = checkbox.findElement(By.xpath("./.."));
                            List<WebElement> textViews = parent.findElements(By.xpath(".//android.widget.TextView"));

                            for (WebElement textView : textViews) {
                                String text = textView.getText();
                                if (text != null && text.equals("English")) {
                                    String checked = checkbox.getAttribute("checked");
                                    if (checked != null && checked.equals("true")) {
                                        click(checkbox);
                                        System.out.println("✓ English checkbox unchecked (method 2)");
                                        englishUnchecked = true;
                                        break;
                                    }
                                }
                            }
                        }
                        if (englishUnchecked) break;
                    } catch (Exception e) {
                        continue;
                    }
                }
            }

            if (!englishUnchecked) {
                System.out.println("Could not find or uncheck English checkbox");
                captureScreenshot("english_checkbox_not_found");
            }

        } catch (Exception e) {
            System.out.println("Error unchecking English: " + e.getMessage());
        }
    }

    private void clickOkButton() {
        System.out.println("Looking for OK button...");

        try {
            sleep(200);

            // Пробуем разные варианты OK кнопки
            if (clickIfVisible(okButton, "OK button (by ID)")) {
                return;
            }

            if (clickIfVisible(okButtonByText, "OK button (by text)")) {
                return;
            }

            // Ищем любую кнопку с текстом OK
            List<WebElement> okButtons = driver.findElements(By.xpath("//android.widget.Button[@text='OK']"));
            for (WebElement okBtn : okButtons) {
                if (okBtn.isDisplayed()) {
                    click(okBtn);
                    System.out.println("✓ OK button clicked");
                    sleep(2000);
                    return;
                }
            }

            System.out.println("OK button not found with standard selectors");

        } catch (Exception e) {
            System.out.println("Error clicking OK button: " + e.getMessage());
        }
    }

    private void captureScreenshot(String name) {
        try {
            // Вызываем метод из BaseTest
            ((com.wikipedia.BaseTest) new Object()).captureScreenshot(name);
        } catch (Exception e) {
            System.out.println("Could not capture screenshot: " + e.getMessage());
        }
    }
}