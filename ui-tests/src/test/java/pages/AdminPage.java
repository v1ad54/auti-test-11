package pages;

import asserts.AdminPageAssert;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import lombok.Getter;
import lombok.Setter;

import static com.codeborne.selenide.Selenide.$x;


/**
 * Страница "Администрирование"
 */
@Getter
@Setter
public class AdminPage {

    // --- Элементы страницы ---

    /**
     * Заголовок страницы
     */
    SelenideElement pageTitle = $x("//title[contains(text(), 'Please sign in')]")
            .as("Заголовок страницы авторизации в админку");

    /**
     * Форма авторизации
     */
    SelenideElement loginForm = $x("//form[@action='/login']")
            .as("Форма авторизации");

    /**
     * Строка ввода логина
     */
    SelenideElement loginInput = $x("//*[@id='username']")
            .as("Строка ввода логина");

    /**
     * Строка ввода пароля
     */
    SelenideElement passwordInput = $x("//*[@id='password']")
            .as("Строка ввода пароля");

    /**
     * Кнопка авторизации
     */
    SelenideElement submitButton = $x("//*[@type='submit']")
            .as("Кнопка авторизации");

    /**
     * Строка ввода наименования товара
     */
    SelenideElement goodsNameInput = $x("//*[@id='n-name']")
            .as("Строка ввода наименования товара");

    /**
     * Строка ввода цены товара
     */
    SelenideElement goodsPriceInput = $x("//*[@id='n-price']")
            .as("Строка ввода цены товара");

    /**
     * Кнопка добавления товара
     */
    SelenideElement buttonAdd = $x("//*[@id='add-btn']")
            .as("Кнопка добавления товара");

    /**
     * Сообщение "Товар успешно добавлен!"
     */
    SelenideElement toast = $x("//*[@id='toast-container']//*[@class='toast']")
            .as("Сообщение \"Товар успешно добавлен!\"");

    /**
     * Строка редактирования наименования товара
     */
    @Step("Строка редактирования наименования товара с id = {id}")
    public SelenideElement getEditGoodNameInput(int id) {
        return $x("//*[@id='nm-%d']".formatted(id));
    }

    /**
     * Строка редактирования цены товара
     */
    @Step("Строка редактирования цены товара с id = {id}")
    public SelenideElement getEditGoodPriceInput(int id) {
        return $x("//*[@id='pr-%d']".formatted(id));
    }

    /**
     * Кнопка "Сохранить"
     */
    @Step("Кнопка \"Сохранить\" для товара с id = {id}")
    public SelenideElement getSaveButton(int id) {
        return $x("//button[@class='btn btn-upd' and @data-id='%d']".formatted(id));
    }


    // --- Методы взаимодействия с элементами страницы ---

    /**
     * Ввод логина
     */
    @Step("Ввод логина")
    public AdminPage setLoginInput(String login) {
        loginInput.setValue(login);
        return this;
    }

    /**
     * Ввод пароля
     */
    @Step("Ввод пароля")
    public AdminPage setPasswordInput(String password) {
        passwordInput.setValue(password);
        return this;
    }

    /**
     * Клик по кнопке авторизации
     */
    @Step("Клик по кнопке авторизации")
    public AdminPage clickSubmitButton() {
        submitButton.click();
        return this;
    }

    /**
     * Метод авторизации
     */
    @Step("Авторизация. Ввод логина + Ввод пароля + Клик по кнопке авторизации")
    public AdminPage loginAs(String login, String password) {
        return setLoginInput(login)
                .setPasswordInput(password)
                .clickSubmitButton();
    }

    /**
     * Ввод наименования товара
     */
    @Step("Ввод наименования товара - '{goodsName}'")
    public AdminPage setGoodsNameInput(String goodsName) {
        goodsNameInput.setValue(goodsName);
        return this;
    }

    /**
     * Ввод цены товара (строкой)
     */
    @Step("Ввод цены товара (строкой) - {goodsPrice}")
    public AdminPage setGoodsPriceInput(String goodsPrice) {
        goodsPriceInput.setValue(goodsPrice);
        return this;
    }

    /**
     * Ввод цены товара (числом)
     */
    @Step("Ввод цены товара (числом) - {goodsPrice}")
    public AdminPage setGoodsPriceInput(double goodsPrice) {
        goodsPriceInput.setValue(String.valueOf(goodsPrice));
        return this;
    }

    /**
     * Клик по кнопке добавления товара
     */
    @Step("Клик по кнопке добавления товара")
    public AdminPage clickButtonAdd() {
        buttonAdd.click();
        return this;
    }

    /**
     * Комплексный метод добавления нового товара
     */
    @Step("Добавления нового товара с наименованием '{goodsName}' и ценой {goodsPrice}")
    public AdminPage addGoods(String goodsName, double goodsPrice) {
        return setGoodsNameInput(goodsName)
                .setGoodsPriceInput(goodsPrice)
                .clickButtonAdd();
    }

    /**
     * Изменение строки редактирования наименования товара
     *
     * @param id        - Id товара
     * @param goodsName - новое наименование товара
     */
    @Step("Изменение строки редактирования наименования товара ('{goodsName}')")
    public AdminPage setEditGoodNameInput(int id, String goodsName) {
        getEditGoodNameInput(id).setValue(goodsName);
        return this;
    }

    /**
     * Изменение строки редактирования цены товара
     *
     * @param id         - Id товара
     * @param goodsPrice - новая цена товара
     */
    @Step("Изменение строки редактирования цены товара ('{goodsPrice}')")
    public AdminPage setEditGoodPriceInput(int id, double goodsPrice) {
        getEditGoodPriceInput(id).setValue(String.valueOf((int) goodsPrice));
        return this;
    }

    /**
     * Клик по кнопке "Сохранить" изменение товара
     *
     * @param id - Id товара
     */
    @Step("Клик по кнопке \"Сохранить\" изменение товара")
    public AdminPage clickButtonAdd(int id) {
        getSaveButton(id).click();
        return this;
    }

    /**
     * Комплексный метод изменения товара
     *
     * @param id         - Id товара
     * @param goodsName  - новое наименование товара
     * @param goodsPrice - новая цена товара
     */
    @Step("Комплексное изменение товара (наименование '{goodsName}' цена {goodsPrice})")
    public AdminPage editGoods(int id, String goodsName, double goodsPrice) {
        return setEditGoodNameInput(id, goodsName)
                .setEditGoodPriceInput(id, goodsPrice)
                .clickButtonAdd(id);
    }


    /**
     * Метод для перехода к проверкам
     */
    public AdminPageAssert assertThat() {
        return new AdminPageAssert(this);
    }
}
