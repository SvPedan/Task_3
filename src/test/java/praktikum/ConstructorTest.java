package praktikum;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.pageobject.MainPage;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    public void navigateToSauces() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoadMainPage();

        mainPage.clickSaucesTab();
        assertTrue("Вкладка 'Соусы' не стала активной", mainPage.isTabActive("Соусы"));
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    public void navigateToFillings() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoadMainPage();

        mainPage.clickFillingsTab();
        assertTrue("Вкладка 'Начинки' не стала активной", mainPage.isTabActive("Начинки"));
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    public void navigateToBuns() {
        MainPage mainPage = new MainPage(driver);
        mainPage.waitForLoadMainPage();

        // Сначала переключимся на другой раздел, так как Булки выбраны по умолчанию
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue("Вкладка 'Булки' не стала активной", mainPage.isTabActive("Булки"));
    }
}
