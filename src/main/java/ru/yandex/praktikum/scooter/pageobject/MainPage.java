package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage extends BasePage {

    private static final String MAIN_PAGE_URL = "https://qa-scooter.praktikum-services.ru/";

    private final By cookieButton = By.id("rcc-confirm-button");

    // Кнопки «Заказать»
    private final By topOrderButton = By.xpath(
            "//div[contains(@class,'Header_Nav')]//button[contains(@class,'Button_Button') and text()='Заказать']"
    );
    private final By middleOrderButton = By.xpath(
            "//div[contains(@class,'Home_FinishButton')]//button[contains(@class,'Button_Button') and text()='Заказать']"
    );

    // Логотипы
    private final By scooterLogo = By.className("Header_LogoScooter__3lsAR");
    private final By yandexLogo  = By.className("Header_LogoYandex__3TSOI");

    // FAQ
    private final By faqFirstQuestion = By.id("accordion__heading-0");

    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        super(driver);
        // Selenium 3: таймаут в секундах
        this.wait = new WebDriverWait(driver, 10);
    }

    public void openMainPage() {
        driver.get(MAIN_PAGE_URL);
    }

    public void acceptCookiesIfPresent() {
        if (!driver.findElements(cookieButton).isEmpty()) {
            driver.findElement(cookieButton).click();
        }
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickMiddleOrderButton() {
        driver.findElement(middleOrderButton).click();
    }

    /** Скролл до блока FAQ */
    public void scrollToFaq() {
        WebElement firstQuestion =
                wait.until(ExpectedConditions.visibilityOfElementLocated(faqFirstQuestion));
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView();", firstQuestion);
    }

    /** Клик по вопросу по индексу (0..7) */
    public void clickQuestion(int index) {
        By questionLocator = By.id("accordion__heading-" + index);
        WebElement question =
                wait.until(ExpectedConditions.elementToBeClickable(questionLocator));
        question.click();
    }

    /** Получить текст ответа по индексу вопроса */
    public String getAnswerText(int index) {
        By answerLocator = By.id("accordion__panel-" + index);
        WebElement answer =
                wait.until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return answer.getText();
    }

    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }

    public void clickYandexLogo() {
        driver.findElement(yandexLogo).click();
    }
}
