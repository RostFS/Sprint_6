package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage extends BasePage {

    // ---------- Локаторы первой страницы формы ----------
    private By firstNameInput   = By.xpath("//input[@placeholder='* Имя']");
    private By lastNameInput    = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressInput     = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroInput       = By.xpath("//input[@placeholder='* Станция метро']");
    private By metroDropdownOption = By.className("select-search__option");
    private By phoneInput       = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton       = By.xpath("//button[contains(@class,'Button_Middle') and text()='Далее']");

    // ---------- Локаторы второй страницы формы ----------
    private By dateInput        = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentDropdown     = By.className("Dropdown-control");
    private By rentDropdownOption = By.className("Dropdown-option");
    private By blackScooterCheckbox = By.id("black");
    private By greyScooterCheckbox  = By.id("grey");
    private By commentInput     = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButtonSecondStep = By.xpath("//button[contains(@class,'Button_Middle') and text()='Заказать']");

    // ---------- Модальное окно подтверждения ----------
    private By yesButtonInModal   = By.xpath("//button[contains(text(),'Да')]");
    private By orderModalHeader   = By.className("Order_ModalHeader__3FDaJ");

    // Логотип самоката в хедере (возврат на главную)
    private By scooterLogo = By.cssSelector("a.Header_LogoScooter__3lsAR");

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    // ---------- Заполнение первой страницы ----------

    public void setFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void selectMetroStation(String stationName) {
        driver.findElement(metroInput).click();
        driver.findElement(metroInput).sendKeys(stationName);
        // выбираем первую подходящую
        driver.findElement(metroDropdownOption).click();
    }

    public void setPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // ---------- Заполнение второй страницы ----------

    public void setDate(String date) {
        WebElement dateField = driver.findElement(dateInput);
        dateField.sendKeys(date);
        dateField.sendKeys(Keys.ENTER);
    }

    public void chooseRentPeriod(String periodText) {
        driver.findElement(rentDropdown).click();
        // ищем пункт по тексту
        driver.findElement(By.xpath("//div[contains(@class,'Dropdown-option') and text()='" + periodText + "']")).click();
    }

    public void chooseBlackScooter() {
        driver.findElement(blackScooterCheckbox).click();
    }

    public void chooseGreyScooter() {
        driver.findElement(greyScooterCheckbox).click();
    }

    public void setComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrderButtonOnSecondStep() {
        driver.findElement(orderButtonSecondStep).click();
    }

    // ---------- Модальное окно ----------

    public void clickYesButtonInModal() {
        // Selenium 3: WebDriverWait(WebDriver, long timeoutInSeconds)
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement yesButton = wait.until(
                ExpectedConditions.elementToBeClickable(yesButtonInModal)
        );
        yesButton.click();
    }

    /** Проверяем, что заказ создан – проверяем текст заголовка модального окна */
    public boolean isOrderCreated(String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(orderModalHeader)
        );
        String actualText = header.getText();
        return actualText != null && actualText.contains(expectedText);
    }

    // ---------- Переход по логотипу Самоката ----------

    /** Клик по логотипу самоката — возвращаемся на главную */
    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }
}
