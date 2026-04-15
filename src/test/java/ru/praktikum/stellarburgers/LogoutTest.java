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
@DisplayName("Выход из аккаунта")
public class LogoutTest extends BaseTest {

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
    @DisplayName("Выход по кнопке «Выйти»")
    @Description("Проверка выхода из аккаунта по кнопке «Выйти» в личном кабинете")
    public void logout() {
        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogoutButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        assertTrue(loginPage.isLoginHeaderDisplayed());
    }
}
