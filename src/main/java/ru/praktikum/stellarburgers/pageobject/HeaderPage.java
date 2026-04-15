package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HeaderPage {

    private final WebDriver driver;

    // Кнопка «Конструктор» в хедере
    private final By constructorButton = By.xpath("//p[text()='Конструктор']/..");
    // Кнопка «Личный Кабинет» в хедере
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']/..");
    // Логотип Stellar Burgers
    private final By logo = By.cssSelector(".AppHeader_header__logo__2D0X2");

    public HeaderPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку «Конструктор»")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Нажать кнопку «Личный Кабинет»")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickLogo() {
        driver.findElement(logo).click();
    }

    @Step("Дождаться загрузки хедера")
    public void waitForHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(constructorButton));
    }
}
