package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPageTest extends BaseTest {

    @Test
    public void scooterLogoFromOrderPageReturnsToMainPage() {
        driver.get(BASE_URL + "/order");

        MainPage mainPage = new MainPage(driver);
        mainPage.clickScooterLogo();

        String currentUrl = driver.getCurrentUrl();
        assertEquals(BASE_URL + "/", currentUrl);
    }

    @Test
    public void yandexLogoOpensYandexInNewTab() {
        driver.get(BASE_URL + "/");
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookiesIfPresent();

        mainPage.clickYandexLogo();

        String originalHandle = driver.getWindowHandle();

        // ждём появления новой вкладки
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(driver -> driver.getWindowHandles().size() > 1);

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // ждём, пока URL перестанет быть about:blank
        wait.until(ExpectedConditions.not(
                ExpectedConditions.urlToBe("about:blank")
        ));

        String currentUrl = driver.getCurrentUrl();
        assertTrue(
                currentUrl.contains("dzen.ru") || currentUrl.contains("yandex.ru"),
                "Ожидали открытие страницы Яндекса или Дзена, а получили: " + currentUrl
        );
    }
}
