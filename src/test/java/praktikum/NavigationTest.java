package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.MainPage;
import praktikum.pageobject.ProfilePage;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class NavigationTest extends BaseTest {

    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void setUp() {
        userClient = new UserClient();
        user = UserGenerator.getRandomUser();
        // Создаем юзера через API
        accessToken = userClient.create(user).extract().path("accessToken");

        // Для тестов навигации нам нужно быть авторизованными
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.waitForLoadMainPage();
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на «Личный кабинет»")
    public void navigateToProfilePage() {
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        mainPage.clickProfileButton();
        profilePage.waitForLoadProfilePage();

        assertTrue("Не удалось перейти в личный кабинет",
                driver.getCurrentUrl().contains("account/profile"));
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    public void navigateFromProfileToConstructorViaLink() {
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        mainPage.clickProfileButton();
        profilePage.waitForLoadProfilePage();

        profilePage.clickConstructorLink(); // Кликаем

        mainPage.waitForLoadMainPage(); // Ждем появления "Соберите бургер"
        assertTrue("Раздел 'Булки' должен быть активен", mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    public void navigateFromProfileToConstructorViaLogo() {
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);

        mainPage.clickProfileButton();
        profilePage.waitForLoadProfilePage();

        // Попробуем кликнуть через JS, если обычный клик капризничает
        org.openqa.selenium.WebElement logoElement = driver.findElement(By.xpath(".//div[contains(@class, 'AppHeader_header__logo')]//a"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", logoElement);

        // Ждем, пока URL станет главной
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.urlToBe(BASE_URL));

        mainPage.waitForLoadMainPage();
        assertTrue("Логотип не перевел на главную страницу", mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Выход из аккаунта по кнопке «Выйти» в личном кабинете")
    public void logoutFromProfile() {
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickProfileButton();
        profilePage.waitForLoadProfilePage();
        profilePage.clickLogoutButton();

        loginPage.waitForLoadLoginPage();
        assertTrue("После выхода не отобразилась страница логина",
                loginPage.isLoginHeaderDisplayed());
    }
}
