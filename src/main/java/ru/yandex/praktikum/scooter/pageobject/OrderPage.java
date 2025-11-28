package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage extends BasePage {

    // --- Локаторы первого шага ---

    private final By firstNameInput =
            By.xpath("//input[@placeholder='* Имя']");

    private final By lastNameInput =
            By.xpath("//input[@placeholder='* Фамилия']");

    private final By addressInput =
            By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    private final By metroInput =
            By.xpath("//input[@placeholder='* Станция метро']");

    private final By phoneInput =
            By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    private final By nextButton =
            By.xpath("//button[contains(@class,'Button_Middle') and text()='Далее']");

    // --- Локаторы второго шага ---

    private final By dateInput =
            By.xpath("//input[@placeholder='* Когда привезти самокат']");

    private final By rentDropdown =
            By.className("Dropdown-placeholder");

    private final By blackCheckbox = By.id("black");
    private final By greyCheckbox = By.id("grey");

    private final By commentInput =
            By.xpath("//input[@placeholder='Комментарий для курьера']");

    private final By orderButtonSecondStep =
            By.xpath("//button[contains(@class,'Button_Middle') and text()='Заказать']");

    // --- Модальное окно подтверждения ---

    private final By yesButton =
            By.xpath("//button[text()='Да']");

    private final By orderModalHeader =
            By.xpath("//div[contains(@class,'Order_ModalHeader')]");

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Первый шаг ----------

    public void setFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    /** Выбор станции метро по имени (Черкизовская, Сокольники и т.п.) */
    public void selectMetroStation(String stationName) {
        WebElement metro = driver.findElement(metroInput);
        metro.click();
        metro.sendKeys(stationName);

        // Появляется список станций – кликаем по нужной
        By option = By.xpath(
                "//div[@class='select-search__select']//*[text()='" + stationName + "']"
        );
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement metroOption = wait.until(
                ExpectedConditions.elementToBeClickable(option)
        );
        metroOption.click();
    }

    public void setPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // ---------- Второй шаг ----------

    public void setDate(String date) {
        WebElement dateField = driver.findElement(dateInput);
        dateField.click();
        dateField.sendKeys(date);
        dateField.sendKeys(Keys.ENTER);
    }

    /** Выбор срока аренды – ожидаем значения "сутки", "двое суток", "трое суток" */
    public void chooseRentPeriod(String rentPeriod) {
        driver.findElement(rentDropdown).click();

        String optionText;
        if ("двое суток".equalsIgnoreCase(rentPeriod)) {
            optionText = "двое суток";
        } else if ("трое суток".equalsIgnoreCase(rentPeriod)) {
            optionText = "трое суток";
        } else {
            optionText = "сутки";
        }

        By option = By.xpath(
                "//div[@class='Dropdown-menu']/div[text()='" + optionText + "']"
        );
        driver.findElement(option).click();
    }

    public void chooseBlackScooter() {
        driver.findElement(blackCheckbox).click();
    }

    public void chooseGreyScooter() {
        driver.findElement(greyCheckbox).click();
    }

    public void setComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrderButtonOnSecondStep() {
        driver.findElement(orderButtonSecondStep).click();
    }

    public void clickYesButtonInModal() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(yesButton)
        );
        button.click();
    }

    /** Проверяем, что модалка "Заказ оформлен" появилась и содержит нужный текст */
    public boolean isOrderCreated(String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try {
            WebElement header = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(orderModalHeader)
            );
            String modalText = header.getText();
            return modalText != null && modalText.contains(expectedText);
        } catch (TimeoutException e) {
            return false;
        }
    }
}
