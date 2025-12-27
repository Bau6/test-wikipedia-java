package com.wikipedia.tests;

import com.wikipedia.BaseTest;
import com.wikipedia.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test(description = "Сценарий 1: Проверка запуска приложения и отображения главного экрана")
    public void testAppLaunch() {
        MainPage mainPage = new MainPage();

        System.out.println("Проверка запуска приложения Wikipedia...");

        // Проверяем, что приложение запустилось
        Assert.assertTrue(mainPage.isMainScreenDisplayed(),
                "Главный экран приложения не отображается");

        // Проверяем наличие основных элементов
        mainPage.clickSearchField();
        System.out.println("✓ Поле поиска доступно для взаимодействия");

        mainPage.clearSearch();
        System.out.println("✓ Функция очистки поиска работает");

        System.out.println("✓ Приложение успешно запущено и готово к работе");
    }
}