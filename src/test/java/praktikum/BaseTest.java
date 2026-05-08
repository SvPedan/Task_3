package praktikum;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    @Before
    public void startUp() {
        String browser = System.getProperty("browser", "chrome");
        // Добавляем информацию о браузере в отчет Allure
        io.qameta.allure.Allure.parameter("Браузер", browser);
        io.qameta.allure.Allure.getLifecycle().updateTestCase(tc -> {
            tc.setName(tc.getName() + " (" + browser + ")");
            tc.setHistoryId(tc.getHistoryId() + browser);
        });

        if ("yandex".equals(browser)) {
            WebDriverManager.chromedriver().browserVersion("146").setup();

            ChromeOptions options = new ChromeOptions();
            options.setBinary("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe");

            // Аргументы для стабильности Яндекс.Браузера
            options.addArguments("--no-sandbox"); // Обход ограничений ОС
            options.addArguments("--disable-dev-shm-usage"); // Предотвращает падение из-за нехватки памяти
            options.addArguments("--remote-allow-origins=*"); // Решает проблему "SessionNotCreated" в новых Chromium
            options.addArguments("--disable-gpu"); // Отключает графическое ускорение (часто мешает тестам)

            driver = new ChromeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }


    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
