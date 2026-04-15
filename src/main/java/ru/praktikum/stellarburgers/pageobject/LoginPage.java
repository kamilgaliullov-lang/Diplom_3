package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;

    public static final String URL = "https://stellarburgers.education-services.ru/login";

    // Заголовок «Вход»
    private final By loginHeader = By.xpath("//h2[text()='Вход']");
    // Поле ввода email
    private final By emailField = By.xpath("//label[text()='Email']/../input");
    // Поле ввода пароля
    private final By passwordField = By.xpath("//label[text()='Пароль']/../input");
    // Кнопка «Войти»
    private final By loginButton = By.xpath("//button[text()='Войти']");
    // Ссылка «Зарегистрироваться»
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    // Ссылка «Восстановить пароль»
    private final By recoverPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки страницы входа")
    public void waitForLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(loginHeader));
    }

    @Step("Проверить отображение заголовка «Вход»")
    public boolean isLoginHeaderDisplayed() {
        return driver.findElement(loginHeader).isDisplayed();
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку «Войти»")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Выполнить вход с email: {email}")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLoginButton();
    }

    @Step("Нажать ссылку «Зарегистрироваться»")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    @Step("Нажать ссылку «Восстановить пароль»")
    public void clickRecoverPasswordLink() {
        driver.findElement(recoverPasswordLink).click();
    }
}
