package tests;

import pages.AdminPage;
import config.UiProperties;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;
import utils.ApiUtils;

import java.util.Random;

import static com.codeborne.selenide.Selenide.open;


/**
 * Тест: 2.3. Войти в админку и добавить товар. Проверить уведомление после добавления товара.
 */
@Tag("TestUI")
@DisplayName("Тест: 2.3. Войти в админку и добавить товар. Проверить уведомление после добавления товара.")
public class AddGoodTest extends BaseTest {

    /**
     * Id тестового товара
     */
    Integer id;
    /**
     * Наименование тестового товара
     */
    String goodName = UiProperties.appConfig.prefGoodsName() +
            new Random().nextInt(
                    UiProperties.appConfig.goodsRandomMinNum(),
                    UiProperties.appConfig.goodsRandomMaxNum()
            );
    /**
     * Цена полученного товара
     */
    int goodPrice = new Random().nextInt(
            UiProperties.appConfig.goodsRandomMinPrice(),
            UiProperties.appConfig.goodsRandomMaxPrice()
    );

    /**
     * Страница "Администрирование"
     */
    private AdminPage adminPage;


    @BeforeEach
    @Step("Откроем страницу \"Администрирование\"")
    void openBrowser() {
        // Откроем окно на главной странице
        open(UiProperties.appConfig.url());

        // Откроем страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    @DisplayName("Тест: 2.3. Войти в админку и добавить товар. Проверить уведомление после добавления товара.")
    void addGoodTest() {
        // Проверим что форма авторизации отображается корректно
        adminPage.assertThat()
                .allElementsLoginFormAreVisible();

        adminPage.loginAs(UiProperties.appConfig.login(), UiProperties.appConfig.password())     // Авторизуемся в админке
                .assertThat().allElementsAddGoodsFormAreVisible()   // Проверим что страница админки отображается корректно
                .actual().addGoods(goodName, goodPrice)  // Добавим товар
                .assertThat().toastIsVisible();     // Проверим уведомление после добавления товара
    }

    @AfterEach
    @Step("Очистка созданного в тесте")
    void deleteTestData() {
        // Вернемся на главную страницу
        open(UiProperties.appConfig.url());

        // Получим Id созданного в тесте товара
        id = mainPage.getGoodsCardId(goodName, goodPrice);

        // Удаление товара через Utils класс
        if (id != null) {
            ApiUtils.deleteGood(id);
        }
    }

}
