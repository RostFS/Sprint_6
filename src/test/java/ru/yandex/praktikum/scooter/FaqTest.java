package ru.yandex.praktikum.scooter;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.provider.Arguments;

public class FaqTest extends BaseTest {

    // Берём не весь текст, а ключевую часть — так тесты менее хрупкие
    private static Stream<Arguments> faqData() {
        return Stream.of(
                Arguments.of(
                        0,
                        "Сутки — 400 рублей"
                ),
                Arguments.of(
                        1,
                        "один заказ — один самокат"
                )
        );
    }

    @ParameterizedTest(name = "FAQ: проверка вопроса #{0}")
    @MethodSource("faqData")
    public void faqAnswersShouldBeCorrect(int questionIndex, String expectedPart) {
        MainPage mainPage = new MainPage(driver);

        driver.get(BASE_URL + "/");
        mainPage.acceptCookiesIfPresent();

        mainPage.scrollToFaq();
        mainPage.clickQuestion(questionIndex);

        String answerText = mainPage.getAnswerText(questionIndex);

        assertTrue(
                answerText.contains(expectedPart),
                "Текст ответа на вопрос " + questionIndex +
                        " не содержит ожидаемую часть: \"" + expectedPart +
                        "\". Фактически: \"" + answerText + "\""
        );
    }
}
