import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Задача 4: реализовать метод, который с помощью Stream API превращает массив строк в массив Integer.
 * Строки, не являющиеся цифрами, удаляются.
 */
@DisplayName("Задача 4: массив строк преобразуется в массив Integer, нечисловые элементы удаляются")
public class ConvertToIntegersTest {

    private static final Random RANDOM = new Random();

    private static final String ALPHABET =
            "abcdefghijklmnopqrstuvwxyz" +
                    "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                    "абвгдеёжзийклмнопрстуфхцчшщъыьэюя" +
                    "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ" +
                    "~!@#$%^&*()_-=\\,./|";


    /**
     * Преобразует массив строк в массив Integer,
     * отбрасывая строки, не являющиеся целыми числами.
     */
    public static Integer[] convertToIntegers(String[] strings) {
        return Arrays.stream(strings)
                .filter(s -> s.matches("-?\\d+"))
                .map(Integer::parseInt)
                .toArray(Integer[]::new);
    }

    /**
     * Генерирует случайную строку заданной длины
     * из букв русского и английского алфавитов, а так же спецсимволов.
     *
     * @param length    длина результирующей строки (>= 0)
     * @return          случайная строка длины {@code length}
     */
    /**
     *
     * @param length
     * @return
     */
    public static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(
                    RANDOM.nextInt(ALPHABET.length())
            ));
        }

        return sb.toString();
    }

    /**
     * Случайная строка соответствующая целому числу.
     */
    private static String randomNumeric() {
        return String.valueOf(
                RANDOM.nextInt(-1000, 1001)
        );
    }

    /**
     * Случайная строка не соответствующая целому числу.
     */
    private static String randomNotNumeric() {
        String result;
        do {
            result = switch (RANDOM.nextInt(4)) {
                case 0 -> "";
                case 1 -> generateRandomString(RANDOM.nextInt(15)) + RANDOM.nextInt(1000);
                case 2 -> RANDOM.nextInt(1000) + generateRandomString(RANDOM.nextInt(15));
                default -> generateRandomString(RANDOM.nextInt(15));
            };
        }
        // На случай если generateRandomString вернет "" или "-". Может получиться число...
        while (result.matches("-?\\d+"));

        return result;
    }

    @RepeatedTest(10)
    @DisplayName("Только числа - все строки преобразуются в числа")
    void onlyNumbers() {
        int size = 1 + RANDOM.nextInt(25);
        String[] input = new String[size];
        Integer[] expected = new Integer[size];

        for (int i = 0; i < size; i++) {
            input[i] = randomNumeric();
            expected[i] = Integer.parseInt(input[i]);
        }

        Integer[] output = convertToIntegers(input);
        assertArrayEquals(expected, output,
                "Массив строк %s не соответствует массиву чисел %s."
                        .formatted(Arrays.toString(input), Arrays.toString(output))
        );
    }

    @RepeatedTest(10)
    @DisplayName("Только не числа - должен быть пустой массив")
    void noNumbers() {
        int size = 1 + RANDOM.nextInt(25);
        String[] input = new String[size];
        for (int i = 0; i < size; i++) {
            input[i] = randomNotNumeric();
        }

        Integer[] result = convertToIntegers(input);
        assertEquals(0, result.length,
                "Должен быть пустой массив, а получили: %s"
                        .formatted(Arrays.toString(input))
        );
    }

    @RepeatedTest(10)
    @DisplayName("Смешанный ввод: нечисловые отбрасываются, порядок сохраняется")
    void mixedInput() {
        int size = RANDOM.nextInt(25);
        String[] input = new String[size];

        for (int i = 0; i < size; i++) {
            input[i] = RANDOM.nextBoolean() ? randomNumeric() : randomNotNumeric();
        }

        Integer[] output = convertToIntegers(input);

        for (int i = 0, j = 0; i < size; i++) {
            if (input[i].matches("-?\\d+")) {
                assertEquals(Integer.parseInt(input[i]), output[j],
                        "Массив строк %s не преобразован в массив чисел. Выходной массив чисел: %s."
                                .formatted(Arrays.toString(input), Arrays.toString(output))
                );
                j++;
            }
        }
    }

    @Test
    @DisplayName("Пустой вход - пустой выход")
    void emptyInput() {
        Integer[] output = convertToIntegers(new String[]{});
        assertEquals(0, output.length,
                "Массив чисел должен быть пустой. А получили: %s"
                        .formatted(Arrays.toString(output))
        );
    }

}