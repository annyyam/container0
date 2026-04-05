package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тестовый класс {@code IntContainerTest} проверяет корректность работы контейнера {@link IntContainer}.
 *
 * <p>
 * С помощью JUnit 5 проверяются методы:
 * <ul>
 *     <li>{@link IntContainer#add(int)}</li>
 *     <li>{@link IntContainer#get(int)}</li>
 *     <li>{@link IntContainer#remove(int)}</li>
 *     <li>{@link IntContainer#size()}</li>
 * </ul>
 */
class IntContainerTest {

    /**
     * Проверяет корректность работы методов {@link IntContainer#add(int)} и {@link IntContainer#size()}.
     * Добавляет два элемента и проверяет, что размер контейнера увеличился соответственно.
     */
    @Test
    void testAddAndSize() {
        IntContainer container = new IntContainer();
        container.add(10);
        container.add(20);

        assertEquals(2, container.size());
    }


    /**
     * Проверяет корректность работы метода {@link IntContainer#get(int)}.
     * Добавляет элемент и получает его по индексу.
     */
    @Test
    void testGet() {
        IntContainer container = new IntContainer();
        container.add(5);

        assertEquals(5, container.get(0));
    }


    /**
     * Проверяет корректность работы метода {@link IntContainer#remove(int)}.
     * Добавляет два элемента, удаляет первый и проверяет, что контейнер уменьшился и оставшийся элемент находится на правильной позиции.
     */
    @Test
    void testRemove() {
        IntContainer container = new IntContainer();
        container.add(1);
        container.add(2);

        container.remove(0);

        assertEquals(1, container.size());
        assertEquals(2, container.get(0));
    }

    /**
     * Проверяет, что метод {@link IntContainer#get(int)} выбрасывает {@link IndexOutOfBoundsException}
     * при попытке получить элемент по несуществующему индексу.
     */
    @Test
    void testGetInvalidIndex() {
        IntContainer container = new IntContainer();

        assertThrows(IndexOutOfBoundsException.class, () -> container.get(0));
    }
}