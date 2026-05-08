package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private final WebDriver driver;

    // Кнопка "Войти в аккаунт"
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    // Кнопка "Личный Кабинет"
    private final By profileButton = By.xpath(".//p[text()='Личный Кабинет']");
    // Заголовок "Соберите бургер" (для проверки перехода на главную)
    private final By mainHeader = By.xpath(".//h1[text()='Соберите бургер']");

    // Разделы конструктора
    private final By bunsTab = By.xpath(".//span[text()='Булки']/parent::div");
    private final By saucesTab = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingsTab = By.xpath(".//span[text()='Начинки']/parent::div");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик на кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик на кнопку 'Личный Кабинет'")
    public void clickProfileButton() {
        driver.findElement(profileButton).click();
    }

    @Step("Клик на раздел 'Булки'")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Клик на раздел 'Соусы'")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Клик на раздел 'Начинки'")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    @Step("Проверка активности раздела")
    public boolean isTabActive(String tabName) {
        By activeTab = By.xpath(".//div[contains(@class,'tab_tab_type_current')]//span[text()='" + tabName + "']");
        return driver.findElements(activeTab).size() > 0;
    }

    @Step("Ожидание загрузки главной страницы")
    public void waitForLoadMainPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(mainHeader));
    }
}
