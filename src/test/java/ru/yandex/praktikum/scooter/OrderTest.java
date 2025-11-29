package ru.yandex.praktikum.scooter;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.scooter.pageobject.MainPage;
import ru.yandex.praktikum.scooter.pageobject.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.provider.Arguments;

public class OrderTest extends BaseTest {

    // Один источник данных для обоих тестов
    private static Stream<Arguments> orderTestData() {
        return Stream.of(
                Arguments.of(
                        "Иван", "Иванов", "Москва, Тестовая 1", "Черкизовская",
                        "+79991234567", "31.12.2025", "сутки", "black",
                        "Позвонить за час", "Заказ оформлен"
                ),
                Arguments.of(
                        "Пётр", "Петров", "Москва, Тестовая 2", "Сокольники",
                        "+79997654321", "01.01.2026", "двое суток", "grey",
                        "Без комментариев", "Заказ оформлен"
                )
        );
    }

    @ParameterizedTest(name = "Заказ через ВЕРХНЮЮ кнопку: {0} {1}")
    @MethodSource("orderTestData")
    public void orderScooterFromTopButton(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String date,
            String rent,
            String color,
            String comment,
            String expectedText
    ) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // Открываем главную через общий BASE_URL
        driver.get(BASE_URL + "/");
        mainPage.acceptCookiesIfPresent();

        // Жмём верхнюю кнопку "Заказать"
        mainPage.clickTopOrderButton();

        // Заполняем форму и проверяем
        makeOrderAndCheck(
                orderPage,
                firstName,
                lastName,
                address,
                metro,
                phone,
                date,
                rent,
                color,
                comment,
                expectedText
        );
    }

    @ParameterizedTest(name = "Заказ через НИЖНЮЮ кнопку: {0} {1}")
    @MethodSource("orderTestData")
    public void orderScooterFromMiddleButton(
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String date,
            String rent,
            String color,
            String comment,
            String expectedText
    ) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // Открываем главную через общий BASE_URL
        driver.get(BASE_URL + "/");
        mainPage.acceptCookiesIfPresent();

        // Жмём нижнюю/среднюю кнопку "Заказать"
        mainPage.clickMiddleOrderButton();

        // Заполняем форму и проверяем
        makeOrderAndCheck(
                orderPage,
                firstName,
                lastName,
                address,
                metro,
                phone,
                date,
                rent,
                color,
                comment,
                expectedText
        );
    }

    /**
     * Общий сценарий оформления заказа и проверки модалки
     */
    private void makeOrderAndCheck(
            OrderPage orderPage,
            String firstName,
            String lastName,
            String address,
            String metro,
            String phone,
            String date,
            String rent,
            String color,
            String comment,
            String expectedText
    ) {
        // Первый шаг
        orderPage.setFirstName(firstName);
        orderPage.setLastName(lastName);
        orderPage.setAddress(address);
        orderPage.selectMetroStation(metro);
        orderPage.setPhone(phone);
        orderPage.clickNextButton();

        // Второй шаг
        orderPage.setDate(date);
        orderPage.chooseRentPeriod(rent);

        if ("black".equalsIgnoreCase(color)) {
            orderPage.chooseBlackScooter();
        } else if ("grey".equalsIgnoreCase(color) || "gray".equalsIgnoreCase(color)) {
            orderPage.chooseGreyScooter();
        }

        orderPage.setComment(comment);
        orderPage.clickOrderButtonOnSecondStep();

        // Модалка подтверждения
        orderPage.clickYesButtonInModal();

        boolean isOrderCreated = orderPage.isOrderCreated(expectedText);
        assertTrue(isOrderCreated, "Модальное окно с текстом '" + expectedText + "' не появилось");
    }
}
