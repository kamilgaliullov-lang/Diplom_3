package ru.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.praktikum.stellarburgers.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(AllureJunit5.class)
@DisplayName("Конструктор — переходы по разделам")
public class ConstructorSectionsTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("Проверка перехода к разделу «Булки» по клику на таб")
    public void switchToBunsSection() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();

        // Сначала переключаемся на другой таб, потом обратно на Булки
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertEquals("Булки", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("Проверка перехода к разделу «Соусы» по клику на таб")
    public void switchToSaucesSection() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();

        mainPage.clickSaucesTab();

        assertEquals("Соусы", mainPage.getActiveTabText());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("Проверка перехода к разделу «Начинки» по клику на таб")
    public void switchToFillingsSection() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();

        mainPage.clickFillingsTab();

        assertEquals("Начинки", mainPage.getActiveTabText());
    }
}
