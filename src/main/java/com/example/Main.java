package com.example;

/**
 * Класс {@code Main} используется для демонстрации работы контейнера {@link IntContainer}.
 * <p>
 * В методе {@code main} показаны примеры:
 * <ul>
 *     <li>добавления элементов в контейнер</li>
 *     <li>получения элементов по индексу</li>
 *     <li>удаления элемента</li>
 *     <li>вывода текущего состояния контейнера</li>
 * </ul>
 */
public class Main {
    public static void main(String[] args) {
        IntContainer container = new IntContainer();
        container.add(1);
        container.add(2);
        container.add(3);
        container.remove(1);
        System.out.println(container.get(0));
        System.out.println(container.get(1));
        System.out.println(container);
    }
}
