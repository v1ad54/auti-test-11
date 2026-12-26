package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("TestUI")
@DisplayName("Простой тест для проверки")
public class SmokeTest {
    @Test
    @Tag("TestSmokeUI")
    void smoke() {
        System.out.println("Smoke UI Ok");
    }
}