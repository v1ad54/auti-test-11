package tests;

import pages.AdminPage;
import config.UiProperties;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.open;

@Tag("TestUI")
@DisplayName("Авторизоваться в админке, проверить что страница отображается корректно")
public class AdminPageTest extends BaseTest {

    /**
     * Страница "Администрирование"
     */
    private AdminPage adminPage;


    @BeforeEach
    @Step("Откроем страницу \"Администрирование\"")
    public void openBrowser() {
        // Откроем окно на главной странице
        open(UiProperties.appConfig.url());

        // Откроем страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    @DisplayName("Авторизоваться в админке, проверить что страница отображается корректно")
    public void adminPageTest() {
        // Проверим что форма авторизации отображается корректно
        adminPage.assertThat()
                .allElementsLoginFormAreVisible();

        // Авторизуемся в админке
        adminPage.loginAs(UiProperties.appConfig.login(), UiProperties.appConfig.password());

        // Проверим что страница админки отображается корректно
        adminPage.assertThat()
                .allElementsAddGoodsFormAreVisible();

    }


    @AfterEach
    @Step("Очистка созданного в тесте")
    void deleteTestData() {

    }

}
