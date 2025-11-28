package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage extends BasePage {

    // URL главной страницы
    private static final String MAIN_PAGE_URL = "https://qa-scooter.praktikum-services.ru/";

    // Кнопка принятия куков "да все привыкли"
    private final By cookieButton = By.id("rcc-confirm-button");

    // Блок FAQ и элементы вопросов/ответов
    private final By faqFirstQuestion =
            By.id("accordion__heading-0"); // первый вопрос, чтобы проскроллить к блоку

    private final By faqQuestions =
            By.xpath("//div[contains(@class,'accordion__button')]");

    private final By faqAnswers =
            By.xpath("//div[contains(@class,'accordion__panel')]");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    /** Открыть главную страницу */
    public void open() {
        driver.get(MAIN_PAGE_URL);
    }

    /** Принять куки, если баннер отображается */
    public void acceptCookiesIfPresent() {
        if (!driver.findElements(cookieButton).isEmpty()) {
            driver.findElement(cookieButton).click();
        }
    }

    /** Проскроллить до блока с FAQ (по первому вопросу) */
    public void scrollToFaq() {
        WebElement firstQuestion = driver.findElement(faqFirstQuestion);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView();", firstQuestion);
    }

    /** Клик по вопросу с нужным индексом (0–7) */
    public void clickQuestion(int index) {
        WebElement question = driver.findElements(faqQuestions).get(index);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", question);
        question.click();
    }

    /** Получить текст ответа по индексу вопроса */
    public String getAnswerText(int index) {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement answer = driver.findElements(faqAnswers).get(index);
        wait.until(ExpectedConditions.visibilityOf(answer));
        return answer.getText();
    }
}
