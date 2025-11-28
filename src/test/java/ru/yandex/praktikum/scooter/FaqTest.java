package ru.yandex.praktikum.scooter;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для блока «Вопросы о важном»")
public class FaqTest extends BaseTest {

    @DisplayName("FAQ: у всех вопросов корректный текст ответа")
    @ParameterizedTest(name = "FAQ: вопрос #{0} показывает верный текст")
    @CsvSource({
            // index,                     часть ожидаемого текста ответа
            "0, 'Сутки — 400 рублей'",
            "1, 'можете просто сделать несколько заказов — один за другим'",
            "2, 'Отсчёт времени аренды начинается'",
            "3, 'Только начиная с завтрашнего дня'",
            "4, 'если что-то срочное — всегда можно позвонить в поддержку'",
            "5, 'Самокат приезжает к вам с полной зарядкой'",
            "6, 'Да, пока самокат не привезли'",
            "7, 'Всем самокатов! И Москве, и Московской области'"
    })
    void faqAnswerTextIsCorrect(int questionIndex, String expectedPart) {
        // Открываем главную страницу
        MainPage mainPage = new MainPage(driver);

        // Если есть баннер с куками — закрываем
        mainPage.acceptCookiesIfPresent();

        // Прокручиваем до блока FAQ
        mainPage.scrollToFaq();

        // Кликаем по вопросу
        mainPage.clickQuestion(questionIndex);

        // Берём текст ответа
        String answerText = mainPage.getAnswerText(questionIndex);

        // Проверяем, что нужный кусочек текста входит в ответ
        assertTrue(
                answerText.contains(expectedPart),
                "Неверный текст ответа для вопроса #" + questionIndex +
                        ". Ожидали, что строка будет содержать: \"" + expectedPart +
                        "\", а получили: \"" + answerText + "\""
        );
    }

    // Дополнительный одиночный тест (если он нужен по заданию):
    // @Test
    // void firstQuestionHasAnswer() { ... }
}
