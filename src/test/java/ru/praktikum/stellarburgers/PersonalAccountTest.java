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
@DisplayName("Переход в личный кабинет")
public class PersonalAccountTest extends BaseTest {

    private String email;
    private String password;

    @BeforeEach
    public void createAndLogin() {
        email = UUID.randomUUID().toString().substring(0, 8) + "@test.com";
        password = "password123";
        UserApi.createUser(email, password, "TestUser");
        accessToken = UserApi.login(email, password);

        driver.get(LoginPage.URL);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForLoad();
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoad();
    }

    @Test
    @DisplayName("Переход в личный кабинет")
    @Description("Проверка перехода в личный кабинет по клику на «Личный Кабинет»")
    public void goToPersonalAccount() {
        HeaderPage headerPage = new HeaderPage(driver);
        headerPage.clickPersonalAccountButton();

        AccountPage accountPage = new AccountPage(driver);
        accountPage.waitForLoad();
        assertTrue(accountPage.isProfileLinkDisplayed());
    }
}
