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
 * Тест: 2.2. Добавить в корзину несколько разных товаров и проверить, что общая цена в корзине считается корректно.
 */
@Tag("TestUI")
@DisplayName("Тест: 2.2. Добавить в корзину несколько разных товаров и проверить, что общая цена в корзине считается корректно.")
public class CheckTotalPriceTest extends BaseTest {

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
        // Создадим и запомним несколько тестовых товаров
        for (int i = 0; i < new Random().nextInt(1, 10); i++) {
            listGoods.add(createTestGood());
        }

        // Откроем главную страницу
        Selenide.open(UiProperties.appConfig.url());
    }

    @Test
    @DisplayName("Тест: 2.2. Добавить в корзину несколько разных товаров и проверить, что общая цена в корзине считается корректно.")
    void checkTotalPriceTest() {
        // Добавим тестовые товары в корзину
        listGoods.forEach(item -> {
            // Проверим, что товар виден на витрине
            mainPage.assertThat()
                    .goodCardIsVisible(item.good().name(), item.good().price()) // По наименованию и цене
                    .goodCardIsVisible(item.id()); // По id

            // Добавим товар в корзину
            mainPage.clickButtonGoodsToCart(item.id())
                    .assertThat()
                    .toastDisappears(UiProperties.appConfig.toastDisappears()); // Подождем когда исчезнет сообщение о том что товар добавлен в корзину
        });

        // Перейдем в корзину
        cartPage = mainPage.clickCartButton();

        cartPage.assertThat()
                .isOpened()    // Проверим, что корзина открылась
                .totalPriceMatchesGoodsSum(listGoods);  // Проверяем общую сумму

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
