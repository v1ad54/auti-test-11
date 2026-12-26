package asserts;

import pages.AdminPage;
import io.qameta.allure.Step;
import org.assertj.core.api.AbstractAssert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

public class AdminPageAssert extends AbstractAssert<AdminPageAssert, AdminPage> {

    public AdminPageAssert(AdminPage actual) {
        super(actual, AdminPageAssert.class);
    }

    /**
     * Проверка заголовка страницы
     */
    @Step("Заголовок страницы виден")
    public AdminPageAssert pageTitleExists() {
        actual.getPageTitle().should(exist);
        return this;
    }

    /**
     * Проверка формы авторизации
     */
    @Step("Форма авторизации видна")
    public AdminPageAssert loginFormIsVisible() {
        actual.getLoginForm().should(visible);
        return this;
    }

    /**
     * Проверка строки ввода логина
     */
    @Step("Строка ввода логина видна")
    public AdminPageAssert loginInputIsVisible() {
        actual.getLoginInput().should(visible);
        return this;
    }

    /**
     * Проверка строки ввода пароля
     */
    @Step("Строка ввода пароля видна")
    public AdminPageAssert passwordInputIsVisible() {
        actual.getPasswordInput().should(visible);
        return this;
    }

    /**
     * Проверка кнопки авторизации
     */
    @Step("Кнопка авторизации видна")
    public AdminPageAssert submitButtonIsVisible() {
        actual.getSubmitButton().should(visible);
        return this;
    }

    /**
     * Общая проверка, что вся форма авторизации отображается корректно
     */
    @Step("Вся форма авторизации отображается корректно")
    public AdminPageAssert allElementsLoginFormAreVisible() {
        return pageTitleExists()
                .loginFormIsVisible()
                .loginInputIsVisible()
                .passwordInputIsVisible()
                .submitButtonIsVisible();
    }

    /**
     * Проверка строки ввода наименования товара
     */
    @Step("Строка ввода наименования товара видна")
    public AdminPageAssert goodsNameInputIsVisible() {
        actual.getGoodsNameInput().should(visible);
        return this;
    }

    /**
     * Проверка строки ввода цены товара
     */
    @Step("Строка ввода цены товара видна")
    public AdminPageAssert goodsPriceInputIsVisible() {
        actual.getGoodsPriceInput().should(visible);
        return this;
    }

    /**
     * Проверка кнопки добавления товара
     */
    @Step("Кнопка добавления товара видна")
    public AdminPageAssert buttonAddIsVisible() {
        actual.getButtonAdd().should(visible);
        return this;
    }

    /**
     * Общая проверка, что вся форма добавления товара отображается корректно
     */
    @Step("Вся форма добавления товара отображается корректно")
    public AdminPageAssert allElementsAddGoodsFormAreVisible() {
        return goodsNameInputIsVisible()
                .goodsPriceInputIsVisible()
                .buttonAddIsVisible();
    }

    /**
     * Проверка сообщения "Товар успешно добавлен!"
     */
    @Step("Сообщение \"Товар успешно добавлен!\" видно")
    public AdminPageAssert toastIsVisible() {
        actual.getToast().should(visible);
        return this;
    }

    /**
     * Ожидает, пока всплывающее уведомление (тост) исчезнет с экрана
     *
     * @param timeout - максимальное время ожидания закрытия сообщения, в милисекундах
     */
    @Step("Ожидаем пока всплывающее уведомление (тост) исчезнет с экрана")
    public AdminPageAssert toastDisappears(long timeout) {
        actual.getToast().should(disappear, Duration.ofMillis(timeout));
        return this;
    }

    /**
     * Проверяет строку редактирования наименования товара
     *
     * @param id - Id товара
     */
    @Step("Строка редактирования наименования товара с id = {id} видна")
    public AdminPageAssert editGoodNameInputIsVisible(int id) {
        actual.getEditGoodNameInput(id).should(visible);
        return this;
    }

    /**
     * Проверяет строку редактирования цены товара
     *
     * @param id - Id товара
     */
    @Step("Строка редактирования цены товара с id = {id} видна")
    public AdminPageAssert editGoodPriceInputIsVisible(int id) {
        actual.getEditGoodPriceInput(id).should(visible);
        return this;
    }

    /**
     * Проверяет кнопку "Сохранить" на товаре
     *
     * @param id - Id товара
     */
    @Step("Кнопка \"Сохранить\" на товаре с id = {id} видна")
    public AdminPageAssert saveButtonIsVisible(int id) {
        actual.getSaveButton(id).should(visible);
        return this;
    }

    /**
     * Общая проверка, что все элементы редактирования товара видны
     *
     * @param id - Id товара
     */
    @Step("Все элементы редактирования товара с id = {id} видны")
    public AdminPageAssert allElementSaveGoodsIsVisible(int id) {
        return editGoodNameInputIsVisible(id)
                .editGoodPriceInputIsVisible(id)
                .saveButtonIsVisible(id);
    }

}
