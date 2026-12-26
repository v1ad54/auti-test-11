import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Задача 1: реализовать компаратор, который сортирует массив по следующему признаку:
 *   все числа сортируются по модулю в порядке убывания.
 *
 * Пример: (-900, 783, 650, -500, -400, 321)
 */
public class CompareAbsTest {

    /**
     * Компаратор: по модулю в порядке убывания.
     */
    public static final Comparator<Integer> COMPARE_ABS =
            (a, b) -> Integer.compare(Math.abs(b), Math.abs(a));

    @Test
    @DisplayName("Пример из задания")
    void exampleFromTask() {
        ArrayList<Integer> numbers = new ArrayList(List.of(-900, 783, 650, -500, -400, 321));
        // Перемешаем его
        Collections.shuffle(numbers);

        // Теперь отсортируем
        Collections.sort(numbers, COMPARE_ABS);

        assertEquals(
                new ArrayList<>(List.of(-900, 783, 650, -500, -400, 321)),
                numbers,
                "Ожидалось: (-900, 783, 650, -500, -400, 321)"
        );
    }

    @RepeatedTest(10)
    @DisplayName("Проверка порядка следования элементов в отсортированном массиве")
    void randomArraysAreSortedByAbsDescending() {
        Random random = new Random();

        Integer[] numbers = new Integer[20];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(-1000, 1000);
        }

        Integer[] sorted = numbers.clone();
        Arrays.sort(sorted, COMPARE_ABS);

        // Проверка порядка следования элементов в отсортированном массиве
        for (int i = 1; i < sorted.length; i++) {
            assertTrue(
                    Math.abs(sorted[i - 1]) >= Math.abs(sorted[i]), // i-1 элемент больше или равен i-му
                    "Сортировка по модулю не работает: " + Arrays.toString(sorted)
            );
        }
    }
}