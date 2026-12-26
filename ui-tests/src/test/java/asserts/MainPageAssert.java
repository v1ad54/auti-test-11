package asserts;

import io.qameta.allure.Step;
import org.assertj.core.api.AbstractAssert;
import pages.MainPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

public class MainPageAssert extends AbstractAssert<MainPageAssert, MainPage> {

    public MainPageAssert(MainPage actual) {
        super(actual, MainPageAssert.class);
    }

    /**
     * Проверка заголовка страницы
     */
    @Step("Заголовок страницы виден")
    public MainPageAssert pageTitleExists() {
        actual.getPageTitle().should(exist);
        return this;
    }

    /**
     * Проверка кнопки "Администрирование"
     */
    @Step("Кнопка \"Администрирование\" видна")
    public MainPageAssert adminButtonIsVisible() {
        actual.getAdminButton().should(visible);
        return this;
    }

    /**
     * Проверка кнопки "Корзина"
     */
    @Step("Кнопка \"Корзина\" видна")
    public MainPageAssert cartButtonIsVisible() {
        actual.getCartButton().should(visible);
        return this;
    }

    /**
     * Проверка карточки товара по наименованию и цене
     */
    @Step("Товар с наименованием '{goodName}' и ценой {goodPrice} виден")
    public MainPageAssert goodCardIsVisible(String goodName, double goodPrice) {
        actual.getGoodsCard(goodName, goodPrice).should(visible);
        return this;
    }

    /**
     * Проверка карточки товара по id
     */
    @Step("Товар с id = {id} виден")
    public MainPageAssert goodCardIsVisible(int id) {
        actual.getGoodsCard(id).should(visible);
        return this;
    }

    /**
     * Проверка количества товаров на счетчике корзины
     */
    @Step("Счетчик товаров в корзине равен {expectedCount}")
    public MainPageAssert cartCounterHasCount(int expectedCount) {
        actual.getCartCounter().shouldHave(exactText(String.valueOf(expectedCount)));
        return this;
    }

    /**
     * Ожидает, пока всплывающее уведомление (тост) исчезнет с экрана
     * Столкнулся с тем что сообщение, о том что товар добавлен в корзину,
     * загораживает кнопку для добавления следующего товара. Поэтому, подождем когда сообщение исчезнет

     * @param timeout - максимальное время ожидания закрытия сообщения, в милисекундах
     */
    @Step("Ожидаем пока всплывающее уведомление (тост) исчезнет с экрана")
    public MainPageAssert toastDisappears(long timeout) {
        actual.getToast().should(disappear, Duration.ofMillis(timeout));
        return this;
    }

}
