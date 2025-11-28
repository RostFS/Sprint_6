package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        // Читаем, в каком браузере запускать тесты. По умолчанию — chrome.
        String browser = System.getProperty("browser", "chrome").toLowerCase();

        switch (browser) {
            case "firefox":
                // путь к geckodriver
                System.setProperty(
                        "webdriver.gecko.driver",
                        "C:\\Tools\\geckodriver\\geckodriver.exe"
                );
                driver = new FirefoxDriver();
                break;

            case "chrome":
            default:
                // путь к chromedriver
                System.setProperty(
                        "webdriver.chrome.driver",
                        "C:\\Tools\\chromedriver\\chromedriver.exe"
                );
                driver = new ChromeDriver();
                break;
        }

        driver.get("https://qa-scooter.praktikum-services.ru/");

        // Сразу закрываем куки, чтобы баннер не перекрывал клики
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
