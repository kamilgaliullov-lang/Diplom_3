package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    private final WebDriver driver;

    public static final String URL = "https://stellarburgers.education-services.ru/forgot-password";

    // Заголовок «Восстановление пароля»
    private final By header = By.xpath("//h2[text()='Восстановление пароля']");
    // Ссылка «Войти»
    private final By loginLink = By.xpath("//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки страницы восстановления пароля")
    public void waitForLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(header));
    }

    @Step("Нажать ссылку «Войти»")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
