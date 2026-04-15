package ru.praktikum.stellarburgers;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import ru.praktikum.stellarburgers.api.UserApi;
import ru.praktikum.stellarburgers.browser.WebDriverFactory;

public abstract class BaseTest {

    protected WebDriver driver;
    protected String accessToken;

    // Браузер по умолчанию — Chrome.
    // Для Яндекс.Браузера: -Dbrowser=yandex
    // Драйвер: yandex.driver.path -> PATH -> авто-загрузка подходящей версии.
    private static final String BROWSER = System.getProperty("browser", "chrome");

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver(BROWSER);
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (accessToken != null) {
            UserApi.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}
