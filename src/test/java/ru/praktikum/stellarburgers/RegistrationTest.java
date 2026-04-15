package ru.praktikum.stellarburgers;

import io.qameta.allure.Description;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.praktikum.stellarburgers.api.UserApi;
import ru.praktikum.stellarburgers.pageobject.LoginPage;
import ru.praktikum.stellarburgers.pageobject.RegisterPage;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Регистрация")
public class RegistrationTest extends BaseTest {

    private static final String NAME = "TestUser";
    private static final String PASSWORD = "password123";

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверка успешной регистрации с корректными данными")
    public void registrationSuccess() {
        String email = UUID.randomUUID().toString().substring(0, 8) + "@test.com";

        driver.get(RegisterPage.URL);
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForLoad();
        registerPage.register(NAME, email, PASSWORD);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        assertTrue(loginPage.isLoginHeaderDisplayed());

        // Сохраняем токен для удаления пользователя в tearDown
        accessToken = UserApi.login(email, PASSWORD);
    }

    @Test
    @DisplayName("Ошибка при коротком пароле")
    @Description("Проверка ошибки для пароля менее 6 символов")
    public void registrationFailsWithShortPassword() {
        String email = UUID.randomUUID().toString().substring(0, 8) + "@test.com";

        driver.get(RegisterPage.URL);
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForLoad();
        registerPage.register(NAME, email, "12345");

        assertTrue(registerPage.isPasswordErrorDisplayed());
    }
}
