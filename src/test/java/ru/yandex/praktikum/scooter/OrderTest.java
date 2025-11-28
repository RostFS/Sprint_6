package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.yandex.praktikum.scooter.pageobject.OrderPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest extends BaseTest {

    @DisplayName("Позитивный сценарий оформления заказа (несколько наборов данных)")
    @ParameterizedTest(name = "Заказ самоката: {0} {1}, станция \"{3}\"")
    @CsvSource({
            // firstName, lastName, address,               metroStation,   phone,           date,        rentPeriod,   color,   comment,                 expectedText
            "'Иван',     'Иванов', 'Москва, Тестовая 1',   'Черкизовская', '+79991234567', '31.12.2025', 'сутки',     'black', 'Позвонить за час',   'Заказ оформлен'",
            "'Пётр',     'Петров', 'Москва, Тестовая 2',   'Сокольники',   '+79997654321', '01.01.2026', 'двое суток','grey',  'Без комментариев',   'Заказ оформлен'"
    })
    public void orderScooterPositive(
            String firstName,
            String lastName,
            String address,
            String metroStation,
            String phone,
            String date,
            String rentPeriod,
            String color,
            String comment,
            String expectedText
    ) {
        // Сразу открываем страницу оформления заказа
        driver.get("https://qa-scooter.praktikum-services.ru/order");

        OrderPage orderPage = new OrderPage(driver);

        // --- Первый шаг ---
        orderPage.setFirstName(firstName);
        orderPage.setLastName(lastName);
        orderPage.setAddress(address);
        orderPage.selectMetroStation(metroStation);
        orderPage.setPhone(phone);
        orderPage.clickNextButton();

        // --- Второй шаг ---
        orderPage.setDate(date);
        orderPage.chooseRentPeriod(rentPeriod);

        if ("black".equalsIgnoreCase(color)) {
            orderPage.chooseBlackScooter();
        } else if ("grey".equalsIgnoreCase(color)) {
            orderPage.chooseGreyScooter();
        }

        orderPage.setComment(comment);
        orderPage.clickOrderButtonOnSecondStep();
        orderPage.clickYesButtonInModal();

        // --- Проверка модального окна ---
        boolean isOrderCreated = orderPage.isOrderCreated(expectedText);

        String errorMessage = "Окно с сообщением об успешном создании заказа не появилось "
                + "или содержит неверный текст.";
        assertTrue(isOrderCreated, errorMessage);
    }
}
