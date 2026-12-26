package tests;

import config.UiProperties;
import pages.MainPage;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Step;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


/**
 * Базовый класс для классов тестирования
 */
public class BaseTest {

    private final String loggerName = "AllureSelenide";

    /**
     * Главная страница
     */
    protected MainPage mainPage;

    @BeforeEach
    @Step("Базовая конфигурация теста")
    public void setUp() {
        // Создаем логер
        SelenideLogger.addListener(
                loggerName,
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );

        // Выводим параметры конфигурации
        UiProperties.printAllConfig();

        // Создадим объект для работы с главной страницей
        mainPage = new MainPage();
    }

    @AfterEach
    @Step("Закрыть браузер и отключить логгер Allure")
    public void tearDown() {
        // Закроем веб-драйвер, что бы изолировать тесты (в частности сбросить логин\пароль)
        Selenide.closeWebDriver();
        SelenideLogger.removeListener(loggerName);
    }

}
