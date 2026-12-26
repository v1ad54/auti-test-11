package tests;

import pages.CartPage;
import com.codeborne.selenide.Selenide;
import config.UiProperties;
import dto.GoodsDto;
import dto.GoodsExtDto;
import io.qameta.allure.Step;
import org.junit.jupiter.api.*;
import utils.ApiUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * Тест: 2.1. Добавить три единицы товара в корзину и оплатить их (общая стоимость не должна превышать 300 рублей).
 * Проверить уведомление об обработке заказа.
 */
@Tag("TestUI")
@DisplayName("Тест: 2.1. Добавить три единицы товара в корзину и оплатить их.")
public class BuyThreeGoodsTest extends BaseTest {

    /**
     * Список тестовых товаров
     */
    List<GoodsExtDto> listGoods = new ArrayList<>();

    /**
     * Страница "Корзина"
     */
    private CartPage cartPage;

    @Step("Генерация товара для теста")
    private GoodsExtDto createTestGood() {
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
    void openBrowser() {
        // Создадим и запомним три тестовых товара
        for (int i = 0; i < 3; i++) {
            listGoods.add(createTestGood());
        }

        // Откроем главную страницу
        Selenide.open(UiProperties.appConfig.url());
    }

    @Test
    @DisplayName("Тест: 2.1. Добавить три единицы товара в корзину и оплатить их.")
    void buyThreeGoodsTest() {
        // Добавим тестовые товары в корзину
        listGoods.forEach(item -> {
            // Проверим, что товар виден на витрине
            mainPage.assertThat()
                    .goodCardIsVisible(item.good().name(), item.good().price()) // По наименованию и цене
                    .goodCardIsVisible(item.id()); // По id

            // Добавим товар в корзину
            mainPage.clickButtonGoodsToCart(item.id());
        });

        // Проверим счетчик товаров в корзине
        mainPage.assertThat()
                .cartCounterHasCount(listGoods.size());

        // Перейдем в корзину
        cartPage = mainPage.clickCartButton();

        cartPage.assertThat().isOpened()    // Проверяем, что корзина открылась
                .actual().clickPayButton()  // Клик по кнопке "Оформить заказ"
                .assertThat().messageIsVisible();   // Проверяем, что появилось сообщение "Заказ принят в обработку!"

    }

    @AfterEach
    @Step("Очистка созданного в тесте")
    void deleteTestData() {
        // Удаление товаров через Utils класс
        listGoods.forEach(good -> ApiUtils.deleteGood(good.id()));

        // Очищаем список тестовых товаров
        listGoods.clear();
    }

}
