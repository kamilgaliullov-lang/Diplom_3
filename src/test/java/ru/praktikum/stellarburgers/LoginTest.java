package ru.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.praktikum.stellarburgers.api.UserApi;
import ru.praktikum.stellarburgers.pageobject.*;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Вход")
public class LoginTest extends BaseTest {

    private String email;
    private String password;

    @BeforeEach
    public void createTestUser() {
        email = UUID.randomUUID().toString().substring(0, 8) + "@test.com";
        password = "password123";
        UserApi.createUser(email, password, "TestUser");
        accessToken = UserApi.login(email, password);
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверка входа через кнопку «Войти в аккаунт» на главной странице")
    public void loginFromMainPage() {
        driver.get(MainPage.URL);
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверка входа через кнопку «Личный кабинет» в хедере")
    public void loginFromPersonalAccount() {
        driver.get(MainPage.URL);
        HeaderPage headerPage = new HeaderPage(driver);
        headerPage.waitForHeader();
        headerPage.clickPersonalAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Проверка входа через ссылку «Войти» на странице регистрации")
    public void loginFromRegisterPage() {
        driver.get(RegisterPage.URL);
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForLoad();
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }

    @Test
    @DisplayName("Вход через форму восстановления пароля")
    @Description("Проверка входа через ссылку «Войти» на странице восстановления пароля")
    public void loginFromForgotPasswordPage() {
        driver.get(ForgotPasswordPage.URL);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.waitForLoad();
        forgotPasswordPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
        assertTrue(mainPage.isAssembleHeaderDisplayed());
    }
}
