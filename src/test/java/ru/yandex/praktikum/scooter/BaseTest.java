package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.concurrent.TimeUnit;

public class BaseTest {

    protected WebDriver driver;

    // Общее место для base URI
    protected static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @BeforeEach
    public void setUp() {
        // Какой браузер использовать:
        // по умолчанию chrome, можно переопределить через -Dbrowser=firefox
        String browser = System.getProperty("browser", "chrome").toLowerCase();

        switch (browser) {
            case "firefox":
            case "ff":
                // Путь к geckodriver
                System.setProperty(
                        "webdriver.gecko.driver",
                        "C:\\Tools\\geckodriver\\geckodriver.exe"
                );
                driver = new FirefoxDriver();
                break;

            case "chrome":
            default:
                // Путь к chromedriver
                System.setProperty(
                        "webdriver.chrome.driver",
                        "C:\\Tools\\chromedriver\\chromedriver.exe"
                );
                driver = new ChromeDriver();
                break;
        }

        // Selenium 3: implicitlyWait(long, TimeUnit)
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
