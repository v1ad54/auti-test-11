package tests;


import pages.AdminPage;
import config.UiProperties;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;
import utils.ApiUtils;

import java.util.Random;

import static com.codeborne.selenide.Selenide.open;

/**
 * Тест: 2.4. Войти в админку и отредактировать товар. Выйти на список товаров и проверить, что изменения применились.
 */
@Tag("TestUI")
@DisplayName("Тест: 2.4. Войти в админку и отредактировать товар. Выйти на список товаров и проверить, что изменения применились.")
public class EditGoodTest extends BaseTest {

    /**
     * Id тестового товара
     */
    static Integer id;

    /**
     * Наименование тестового товара
     */
    static String goodName = UiProperties.appConfig.prefGoodsName() +
            new Random().nextInt(
                    UiProperties.appConfig.goodsRandomMinNum(),
                    UiProperties.appConfig.goodsRandomMaxNum()
            );

    /**
     * Цена полученного товара
     */
    static int goodPrice = new Random().nextInt(
            UiProperties.appConfig.goodsRandomMinPrice(),
            UiProperties.appConfig.goodsRandomMaxPrice()
    );

    /**
     * Страница "Администрирование"
     */
    private AdminPage adminPage;


    @BeforeEach
    @Step("Создание тестового товара и открытие страницы \"Администрирование\"")
    void openBrowser() {
        // Создаем тестовый товар
        id = ApiUtils.createGood(goodName, goodPrice);

        // Откроем окно на главной странице
        open(UiProperties.appConfig.url());

        // Перейдем на страницу "Администрирование"
        adminPage = mainPage.clickAdminButton();
    }

    @Test
    @DisplayName("Тест: 2.4. Войти в админку и отредактировать товар. Выйти на список товаров и проверить, что изменения применились.")
    void editGoodTest() {
        // Сгенерируем новые название и цену товара
        goodName = UiProperties.appConfig.prefChangeGoodsName() +
                new Random().nextInt(
                        UiProperties.appConfig.goodsRandomMinNum(),
                        UiProperties.appConfig.goodsRandomMaxNum()
                );
        goodPrice = new Random().nextInt(
                UiProperties.appConfig.goodsRandomMinPrice(),
                UiProperties.appConfig.goodsRandomMaxPrice()
        );

        adminPage.assertThat().allElementsLoginFormAreVisible() // Проверим, что форма авторизации отображается корректно
                .actual().loginAs(UiProperties.appConfig.login(), UiProperties.appConfig.password()) // Авторизуемся в админке
                .assertThat().allElementSaveGoodsIsVisible(id)   // Проверим, что все элементы редактирования товара видны
                .actual().editGoods(id, goodName, goodPrice);   // Изменим наименование и цену товара

        // Перейдем обратно на главную страницу
        open(UiProperties.appConfig.url());

        // Проверим что на витрине есть товар с новым именем и ценой
        mainPage.assertThat()
                .goodCardIsVisible(goodName, goodPrice);
    }

    @AfterEach
    @Step("Очистка созданного в тесте")
    void deleteTestData() {
        // Удаление товара через Utils класс
        if (id != null) {
            ApiUtils.deleteGood(id);
        }
    }

}
