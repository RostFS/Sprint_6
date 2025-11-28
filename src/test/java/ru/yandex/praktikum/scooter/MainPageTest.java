package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.Test;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPageTest extends BaseTest {

    @Test
    public void mainPageIsOpened() {
        // создаём объект главной страницы, передаём драйвер из BaseTest
        MainPage mainPage = new MainPage(driver);

        // проверим, что мы реально на нужном сайте
        String currentUrl = driver.getCurrentUrl();
        assertTrue(
                currentUrl.contains("qa-scooter.praktikum-services.ru"),
                "Главная страница Самоката не открылась"
        );
    }
}
