package tests;

import config.UiProperties;
import dto.GoodsDto;
import dto.GoodsExtDto;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;
import utils.ApiUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.codeborne.selenide.Selenide.open;

@Tag("TestUI")
@DisplayName("Тест: 2.5. Проверка отображения элементов и взаимодействия с карточками товаров на главной странице")
public class MainPageTest extends BaseTest {

    /**
     * Список тестовых товаров
     */
    static List<GoodsExtDto> listGoods = new ArrayList<>();

    /**
     * Метод для генерации тестовых товаров
     */
    @Step("Генерация товара для теста")
    private static GoodsExtDto createTestGood() {
        String goodName = UiProperties.appConfig.prefGoodsName() +
                new Random().nextInt(
                        UiProperties.appConfig.goodsRandomMinNum(),
                        UiProperties.appConfig.goodsRandomMaxNum()
                );
        int goodPrice = new Random().nextInt(
                UiProperties.appConfig.goodsRandomMinPrice(),
                UiProperties.appConfig.goodsRandomMaxPrice()
        );
        int goodId = ApiUtils.createGood(goodName, goodPrice);

        return new GoodsExtDto(new GoodsDto(goodName, goodPrice), goodId);
    }

    @BeforeEach
    @Step("Создание тестовых товаров и открытие главной страницы")
    public void openBrowser() {
        // Создадим и запомним несколько тестовых товаров
        for (int i = 0; i < new Random().nextInt(1, 10); i++) {
            listGoods.add(createTestGood());
        }

        // Откроем окно на главной странице
        open(UiProperties.appConfig.url());
    }


    @Test
    @DisplayName("Тест: 2.5. Проверка отображения элементов и взаимодействия с карточками товаров на главной странице")
    @Tag("TestSmokeUI")
    public void mainPageTest() {

        // Проверяем, что кнопки отображаются
        mainPage.assertThat()
                .adminButtonIsVisible()
                .cartButtonIsVisible();

        // Проверяем, что карточки товара отображаются
        for (GoodsExtDto item : listGoods) {
            mainPage.assertThat()
                    .goodCardIsVisible(item.good().name(), item.good().price()) // Проверка карточки товара по наименованию и цене
                    .goodCardIsVisible(item.id()); // Проверка карточки товара по id
        }

        // Добавим каждый тестовый товар в корзину
        for (GoodsExtDto item : listGoods) {
            mainPage.clickButtonGoodsToCart(item.id())
                    .assertThat()
                    .toastDisappears(UiProperties.appConfig.toastDisappears()); // Подождем когда исчезнет сообщение о том что товар добавлен в корзину

        }

        // Проверим счетчик товаров в корзине
        mainPage.assertThat()
                .cartCounterHasCount(listGoods.size());

    }

    @AfterEach
    @Step("Очистка созданного в тесте")
    void deleteTestData() {
        // Удаление товаров через Utils класс
        for (GoodsExtDto good : listGoods) {
            ApiUtils.deleteGood(good.id());
        }

        // Очищаем список тестовых товаров
        listGoods.clear();
    }

}