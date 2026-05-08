package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.RegisterPage;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void successRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // Переходим на страницу регистрации
        driver.get(BASE_URL + "register");

        String name = "TestUser";
        String email = "test_user_" + System.currentTimeMillis() + "@yandex.ru";
        String password = "password123";

        registerPage.register(name, email, password);

        // После успешной регистрации перебрасывает на страницу логина
        loginPage.waitForLoadLoginPage();
        assertTrue("Заголовок 'Вход' не отображается", loginPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем (менее 6 символов)")
    public void errorWithShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);

        driver.get(BASE_URL + "register");

        // Пароль из 5 символов
        registerPage.register("Test", "test" + System.currentTimeMillis() + "@ya.ru", "12345");

        assertTrue("Сообщение об ошибке пароля не появилось", registerPage.isPasswordErrorDisplayed());
    }
}
