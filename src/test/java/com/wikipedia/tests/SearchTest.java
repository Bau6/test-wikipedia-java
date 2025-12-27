package com.wikipedia.tests;

import com.wikipedia.BaseTest;
import com.wikipedia.pages.MainPage;
import com.wikipedia.pages.ArticlePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test(description = "Тест поиска статьи с обработкой попапа на детальной странице")
    public void testArticleSearch() {
        System.out.println("=== ТЕСТ ПОИСКА СТАТЬИ ===");

        MainPage mainPage = new MainPage();
        ArticlePage articlePage = new ArticlePage();

        sleep(500);

        // 1. Проверяем главный экран
        System.out.println("1. Проверяем главный экран...");
        boolean isMainScreen = mainPage.isMainScreenDisplayed();
        System.out.println("Главный экран отображается: " + isMainScreen);
        Assert.assertTrue(isMainScreen, "Не на главном экране");

        // 2. Ищем статью
        System.out.println("2. Ищем статью: 'Software testing'");
        String searchQuery = "Software testing";
        mainPage.searchFor(searchQuery);
        System.out.println("Поиск выполнен");

        // 3. Проверяем результаты
        System.out.println("3. Проверяем результаты поиска...");
        int resultsCount = mainPage.getSearchResultsCount();
        System.out.println("Найдено результатов: " + resultsCount);
        System.out.println("Первый результат: " + mainPage.getFirstResultText());

        Assert.assertTrue(resultsCount > 0,
                "Не найдено результатов для '" + searchQuery + "'");

        captureScreenshot("search_results");

        // 4. Открываем статью (попап обработается внутри ArticlePage)
        System.out.println("4. Открываем первую статью...");
        mainPage.selectFirstSearchResult();
        System.out.println("Статья открыта");

        // 5. Получаем заголовок (внутри обрабатывается попап)
        System.out.println("5. Получаем заголовок статьи...");
        String articleTitle = articlePage.getArticleTitle();
        System.out.println("Заголовок статьи: " + articleTitle);

        // 6. Проверяем, что статья открылась
        System.out.println("6. Проверяем, что статья открылась...");
        boolean isArticleOpen = articlePage.isArticleContentDisplayed();
        System.out.println("Статья открыта: " + isArticleOpen);
        Assert.assertTrue(isArticleOpen, "Статья не открылась");

        captureScreenshot("article_opened");

        // 7. Прокручиваем статью
        System.out.println("7. Прокручиваем статью...");
        articlePage.scrollToElementWithText("See also");
        System.out.println("✓ Статья прокручена");

        // 8. Возвращаемся
        System.out.println("8. Возвращаемся на главный экран...");
        articlePage.navigateBack();
        articlePage.navigateBack();

        System.out.println("Возврат выполнен");

        // 9. Проверяем главный экран
        System.out.println("9. Проверяем главный экран после возврата...");
        sleep(200);
        boolean isBackToMain = mainPage.isMainScreenDisplayed();
        System.out.println("Вернулись на главный экран: " + isBackToMain);
        Assert.assertTrue(isBackToMain, "Не вернулись на главный экран");

        System.out.println("\n✅ ТЕСТ ПОИСКА ПРОЙДЕН УСПЕШНО!");
    }

    @Test(description = "Тест последовательного поиска нескольких статей")
    public void testSequentialArticleSearch() {
        System.out.println("=== ТЕСТ ПОСЛЕДОВАТЕЛЬНОГО ПОИСКА ===");

        MainPage mainPage = new MainPage();
        ArticlePage articlePage = new ArticlePage();

        sleep(500);

        // Первый поиск - открываем поле поиска
        System.out.println("\n=== ПЕРВЫЙ ПОИСК: 'Android' ===");
        System.out.println("1. Выполняем первый поиск (откроем поле поиска)...");
        String firstQuery = "Android";
        mainPage.searchFor(firstQuery);
        System.out.println("Поиск '" + firstQuery + "' выполнен");

        int firstResults = mainPage.getSearchResultsCount();
        System.out.println("Найдено результатов для '" + firstQuery + "': " + firstResults);
        Assert.assertTrue(firstResults > 0, "Нет результатов для: " + firstQuery);

        // Открываем первую статью
        System.out.println("2. Открываем статью...");
        mainPage.selectFirstSearchResult();
        System.out.println("Статья открыта");

        // Проверяем статью
        String firstTitle = articlePage.getArticleTitle();
        System.out.println("Заголовок статьи: " + firstTitle);
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), "Статья не открылась");

        // Возвращаемся
        System.out.println("3. Возвращаемся на главный экран...");
        articlePage.navigateBack();
        articlePage.navigateBack();
        sleep(200);
        System.out.println("Возврат выполнен");

        // Второй поиск - НЕ открываем поле поиска, оно уже открыто
        System.out.println("\n=== ВТОРОЙ ПОИСК: 'Java' ===");
        System.out.println("4. Поле поиска уже открыто, просто вводим 'Java'...");
        String secondQuery = "Java";

        try {
            // Проверяем, видно ли поле ввода
            System.out.println("Проверяем состояние поля поиска...");
            // Просто отправляем текст в уже открытое поле
            mainPage.searchFor(secondQuery);
            System.out.println("Поиск '" + secondQuery + "' выполнен");
        } catch (Exception e) {
            System.out.println("Ошибка при поиске '" + secondQuery + "': " + e.getMessage());
            System.out.println("Пробуем очистить и повторить...");
            mainPage.clearSearch();
            mainPage.searchFor(secondQuery);
        }

        int secondResults = mainPage.getSearchResultsCount();
        System.out.println("Найдено результатов для '" + secondQuery + "': " + secondResults);
        Assert.assertTrue(secondResults > 0, "Нет результатов для: " + secondQuery);

        // Открываем статью
        System.out.println("5. Открываем статью...");
        mainPage.selectFirstSearchResult();
        System.out.println("Статья открыта");

        // Проверяем статью
        String secondTitle = articlePage.getArticleTitle();
        System.out.println("Заголовок статьи: " + secondTitle);
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), "Статья не открылась");

        // Возвращаемся
        System.out.println("6. Возвращаемся на главный экран...");
        articlePage.navigateBack();
        articlePage.navigateBack();
        sleep(200);
        System.out.println("Возврат выполнен");

        // Третий поиск - поле поиска всё ещё открыто
        System.out.println("\n=== ТРЕТИЙ ПОИСК: 'Python' ===");
        System.out.println("7. Поле поиска всё ещё открыто, вводим 'Python'...");
        String thirdQuery = "Python";

        try {
            mainPage.searchFor(thirdQuery);
            System.out.println("Поиск '" + thirdQuery + "' выполнен");
        } catch (Exception e) {
            System.out.println("Ошибка при поиске '" + thirdQuery + "': " + e.getMessage());
            System.out.println("Пробуем очистить и повторить...");
            mainPage.clearSearch();
            mainPage.searchFor(thirdQuery);
        }

        int thirdResults = mainPage.getSearchResultsCount();
        System.out.println("Найдено результатов для '" + thirdQuery + "': " + thirdResults);
        Assert.assertTrue(thirdResults > 0, "Нет результатов для: " + thirdQuery);

        // Открываем статью
        System.out.println("8. Открываем статью...");
        mainPage.selectFirstSearchResult();
        System.out.println("Статья открыта");

        // Проверяем статью
        String thirdTitle = articlePage.getArticleTitle();
        System.out.println("Заголовок статьи: " + thirdTitle);
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), "Статья не открылась");

        // Возвращаемся и закрываем поиск
        System.out.println("9. Возвращаемся и закрываем поиск...");
        articlePage.navigateBack();
        articlePage.navigateBack();
        sleep(200);
        mainPage.clearSearch();
        System.out.println("Поиск закрыт");

        // Финальная проверка
        System.out.println("\n=== ФИНАЛЬНАЯ ПРОВЕРКА ===");
        boolean finalCheck = mainPage.isMainScreenDisplayed();
        System.out.println("На главном экране после всех поисков: " + finalCheck);
        Assert.assertTrue(finalCheck, "Не на главном экране после всех поисков");

        System.out.println("\n✅ ТЕСТ ПОСЛЕДОВАТЕЛЬНОГО ПОИСКА ПРОЙДЕН УСПЕШНО!");
        System.out.println("Протестировано запросов: 3");
        System.out.println("1. Android");
        System.out.println("2. Java");
        System.out.println("3. Python");
    }
}