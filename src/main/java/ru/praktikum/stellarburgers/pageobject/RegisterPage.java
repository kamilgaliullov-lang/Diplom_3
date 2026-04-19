package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;

    public static final String URL = "https://stellarburgers.education-services.ru/register";

    // Заголовок «Регистрация»
    private final By registerHeader = By.xpath("//h2[text()='Регистрация']");
    // Поле ввода имени
    private final By nameField = By.xpath("//label[text()='Имя']/../input");
    // Поле ввода email
    private final By emailField = By.xpath("//label[text()='Email']/../input");
    // Поле ввода пароля
    private final By passwordField = By.xpath("//label[text()='Пароль']/../input");
    // Кнопка «Зарегистрироваться»
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    // Ссылка «Войти»
    private final By loginLink = By.xpath("//a[text()='Войти']");
    // Сообщение об ошибке «Некорректный пароль»
    private final By passwordError = By.xpath("//p[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки страницы регистрации")
    public void waitForLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(registerHeader));
    }

    @Step("Ввести имя: {name}")
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку «Зарегистрироваться»")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Зарегистрировать пользователя: {name}, {email}")
    public void register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
    }

    @Step("Нажать ссылку «Войти»")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Проверить отображение ошибки «Некорректный пароль»")
    public boolean isPasswordErrorDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(passwordError));
        return driver.findElement(passwordError).isDisplayed();
    }
}
