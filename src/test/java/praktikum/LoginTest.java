package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.pageobject.*;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private User user;
    private UserClient userClient;
    private String accessToken;

    @Before
    public void prepareData() {
        userClient = new UserClient();
        user = UserGenerator.getRandomUser();
        // Создаем пользователя через API для теста входа
        accessToken = userClient.create(user).extract().path("accessToken");
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginFromMainPage() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickLoginButton();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.waitForLoadMainPage();
        assertTrue("Не удалось войти через главную страницу", mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void loginFromProfileButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.clickProfileButton();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.waitForLoadMainPage();
        assertTrue("Не удалось войти через кнопку личного кабинета", mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegisterPage() {
        MainPage mainPage = new MainPage(driver); // Добавили эту строку
        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);

        driver.get(BASE_URL + "register");
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.waitForLoadMainPage(); // Теперь переменная mainPage существует
        assertTrue("Не удалось войти со страницы регистрации", mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPasswordPage() {
        MainPage mainPage = new MainPage(driver); // Добавили эту строку
        LoginPage loginPage = new LoginPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        driver.get(BASE_URL + "forgot-password");
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());

        mainPage.waitForLoadMainPage(); // Теперь переменная mainPage существует
        assertTrue("Не удалось войти со страницы восстановления пароля", mainPage.isTabActive("Булки"));
    }
}
