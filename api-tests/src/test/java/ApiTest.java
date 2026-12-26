import assertion.BasicApiAssert;
import config.ApiProperties;
import endpoint.GoodsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Random;

@DisplayName("Тесты с лекции по API")
@Tag("TestApi")
public class ApiTest {

    @BeforeEach
    void printConfig() {
        ApiProperties.printConfig();
    }


    @Test
    @DisplayName("Проверка добавления товара через API")
    @Tag("TestSmokeApi")
    void SimpleTest() {
        Response response = GoodsApi.addGoods(
                ApiProperties.apiConfig.prefGoodsName() +
                        new Random().nextInt(
                                ApiProperties.apiConfig.goodsRandomMinNum(),
                                ApiProperties.apiConfig.goodsRandomMaxNum()
                        ), 1.0f);
        response.prettyPrint();
        BasicApiAssert.assertThat(response)
                .statusCodeIsEqual(200);

        GoodsApi.getList().prettyPrint();
    }
}
