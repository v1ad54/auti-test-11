import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Задача 3: реализовать метод, который с помощью Stream API находит в коллекции количество элементов больше 5.
 */
@DisplayName("Задача 3: Определить количество элементов которые больше 5, через Stream API")
public class CountGreaterThanFiveTest {

    private static final Random RANDOM = new Random();

    /**
     * Возвращает количество элементов коллекции, значение которых больше 5.
     *
     * @param collection    коллекция целых чисел
     * @return              количество чисел больше 5
     */
    public static long countGreaterThanFive(Collection<Integer> collection) {
        return collection.stream()
                .filter(n -> n > 5)
                .count();
    }

    @RepeatedTest(10)
    @DisplayName("Все элементы > 5 - результат должен быть равен размеру коллекции")
    void allGreaterThanFive() {
        int size = 1 + RANDOM.nextInt(30);
        List<Integer> collection = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            collection.add(6 + RANDOM.nextInt(95));
        }

        assertEquals(size, countGreaterThanFive(collection),
                "На коллекции %s метод countGreaterThanFive должен вернуть %d"
                        .formatted(collection.toString(), size)
        );
    }

    @RepeatedTest(10)
    @DisplayName("Ни один элемент не > 5 - результат 0")
    void noneGreaterThanFive() {
        int size = 1 + RANDOM.nextInt(30);
        List<Integer> collection = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            collection.add(-100 + RANDOM.nextInt(106)); // от -100 до 5
        }

        assertEquals(0, countGreaterThanFive(collection),
                "На коллекции %s метод countGreaterThanFive должен вернуть %d"
                        .formatted(collection.toString(), 0)
        );
    }

    @Test
    @DisplayName("Пустая коллекция - результат должен быть 0")
    void emptyCollection() {
        assertEquals(0, countGreaterThanFive(List.<Integer>of()),
                "На пустой коллекции метод countGreaterThanFive должен вернуть %d"
                        .formatted(0)
        );
    }

    @RepeatedTest(10)
    @DisplayName("Проверка граничного значения (пятерки не должны считается)")
    void fiveIsNotCounted() {
        int numberOfFives = 1 + RANDOM.nextInt(10); // Количество пятерок
        int numberOfSixes = 1 + RANDOM.nextInt(10); // Количество шестерок

        List<Integer> collection = new ArrayList<>(numberOfFives + numberOfSixes);
        for (int i = 0; i < numberOfFives; i++) collection.add(5);  // добавим пятерки
        for (int i = 0; i < numberOfSixes; i++) collection.add(6);  // добавим шестерки

        assertEquals(numberOfSixes, countGreaterThanFive(collection),
                "Метод countGreaterThanFive должен был подсчитать только количество шестерок. Коллекция: %s"
                        .formatted(collection.toString()));
    }

}