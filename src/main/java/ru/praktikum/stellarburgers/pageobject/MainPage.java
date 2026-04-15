package ru.praktikum.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;

    public static final String URL = "https://stellarburgers.education-services.ru/";

    // Заголовок «Соберите бургер»
    private final By assembleHeader = By.xpath("//h1[text()='Соберите бургер']");
    // Кнопка «Войти в аккаунт»
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    // Кнопка «Оформить заказ»
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");
    // Таб «Булки»
    private final By bunsTab = By.xpath("//span[text()='Булки']/..");
    // Таб «Соусы»
    private final By saucesTab = By.xpath("//span[text()='Соусы']/..");
    // Таб «Начинки»
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/..");
    // Заголовок раздела «Булки»
    private final By bunsSection = By.xpath("//h2[text()='Булки']");
    // Заголовок раздела «Соусы»
    private final By saucesSection = By.xpath("//h2[text()='Соусы']");
    // Заголовок раздела «Начинки»
    private final By fillingsSection = By.xpath("//h2[text()='Начинки']");
    // Активный таб
    private final By activeTab = By.cssSelector(".tab_tab_type_current__2BEPc");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Дождаться загрузки главной страницы")
    public void waitForLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(assembleHeader));
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Проверить отображение заголовка «Соберите бургер»")
    public boolean isAssembleHeaderDisplayed() {
        return driver.findElement(assembleHeader).isDisplayed();
    }

    @Step("Нажать таб «Булки»")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(activeTab).getText().equals("Булки"));
    }

    @Step("Нажать таб «Соусы»")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(activeTab).getText().equals("Соусы"));
    }

    @Step("Нажать таб «Начинки»")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(activeTab).getText().equals("Начинки"));
    }

    @Step("Получить текст активного таба")
    public String getActiveTabText() {
        return driver.findElement(activeTab).getText();
    }

    @Step("Проверить видимость раздела «Булки»")
    public boolean isBunsSectionDisplayed() {
        return driver.findElement(bunsSection).isDisplayed();
    }

    @Step("Проверить видимость раздела «Соусы»")
    public boolean isSaucesSectionDisplayed() {
        return driver.findElement(saucesSection).isDisplayed();
    }

    @Step("Проверить видимость раздела «Начинки»")
    public boolean isFillingsSectionDisplayed() {
        return driver.findElement(fillingsSection).isDisplayed();
    }
}
