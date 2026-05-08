package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProfilePage {
    private final WebDriver driver;

    // Локатор кнопки "Выход"
    private final By logoutButton = By.xpath(".//button[text()='Выход']");
    // Локатор ссылки "Конструктор"
    private final By constructorLink = By.xpath(".//p[text()='Конструктор']");
    // Локатор логотипа Stellar Burgers
    private final By logo = By.xpath(".//div[contains(@class, 'AppHeader_header__logo')]//a");
    // Текст-подсказка в кабинете (для проверки перехода)
    private final By profileInfoText = By.xpath(".//p[contains(text(), 'В этом разделе вы можете изменить свои персональные данные')]");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик на кнопку 'Выход'")
    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }

    @Step("Клик на ссылку 'Конструктор'")
    public void clickConstructorLink() {
        driver.findElement(constructorLink).click();
    }

    @Step("Клик на логотип Stellar Burgers")
    public void clickLogo() {
        driver.findElement(logo).click();
    }

    @Step("Ожидание загрузки личного кабинета")
    public void waitForLoadProfilePage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(profileInfoText));
    }
}
