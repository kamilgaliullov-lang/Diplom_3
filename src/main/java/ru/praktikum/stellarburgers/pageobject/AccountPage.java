package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {

    private final WebDriver driver;

    public static final String URL = "https://stellarburgers.education-services.ru/account/profile";

    // Ссылка «Профиль» в боковом меню
    private final By profileLink = By.xpath("//a[text()='Профиль']");
    // Кнопка «Выход»
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    // Описание в профиле
    private final By profileDescription = By.xpath("//p[contains(text(),'В этом разделе вы можете')]");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки личного кабинета")
    public void waitForLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(profileLink));
    }

    @Step("Проверить отображение ссылки «Профиль»")
    public boolean isProfileLinkDisplayed() {
        return driver.findElement(profileLink).isDisplayed();
    }

    @Step("Нажать кнопку «Выход»")
    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }
}
