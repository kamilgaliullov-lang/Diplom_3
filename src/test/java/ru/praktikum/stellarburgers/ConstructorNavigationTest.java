package ru.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.praktikum.stellarburgers.api.UserApi;
import ru.praktikum.stellarburgers.pageobject.AccountPage;
import ru.praktikum.stellarburgers.pageobject.HeaderPage;
import ru.praktikum.stellarburgers.pageobject.LoginPage;
import ru.praktikum.stellarburgers.pageobject.MainPage;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Переход из личного кабинета в конструктор")
public class ConstructorNavigationTest extends BaseTest {

    @BeforeEach
    public void loginAndGoToAccount() {
        String email = UUID.randomUUID().toString().substring(0, 8) + "@test.com";
        String password = "password123";
        UserApi.createUser(email, password, "TestUser");
        accessToken = UserApi.login(email, password);

        driver.get(LoginPage.URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();

        HeaderPage headerPage = new HeaderPage(driver);
        headerPage.clickPersonalAccountButton();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.waitForLoad();
    }

    @Test
    @DisplayName("Переход по клику на «Конструктор»")
    @Description("Проверка перехода из личного кабинета в конструктор по кнопке «Конструктор»")
    public void goToConstructorByButton() {
        HeaderPage headerPage = new HeaderPage(driver);
        headerPage.clickConstructorButton();

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход по клику на логотип")
    @Description("Проверка перехода из личного кабинета в конструктор по логотипу Stellar Burgers")
    public void goToConstructorByLogo() {
        HeaderPage headerPage = new HeaderPage(driver);
        headerPage.clickLogo();

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }
}
