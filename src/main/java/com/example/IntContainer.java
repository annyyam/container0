package com.example;

/**
 * Класс {@code IntContainer} представляет собой динамический контейнер для хранения целых чисел.
 * <p>
 * Поддерживает операции:
 * <ul>
 *     <li>добавление элементов {@link #add(int)}</li>
 *     <li>получение элемента по индексу {@link #get(int)}</li>
 *     <li>удаление элемента по индексу {@link #remove(int)}</li>
 *     <li>получение текущего количества элементов {@link #size()}</li>
 * </ul>
 * <p>
 */

public class IntContainer {
    /** Массив для хранения элементов */
    private int[] data;
    /** Текущее количество элементов */
    private int size;

    /**
     * Конструктор по умолчанию.
     * Инициализирует контейнер с начальной вместимостью 10 элементов.
     */
    public IntContainer() {
        data = new int[10];
        size = 0;
    }

    /**
     * Добавляет элемент в контейнер.
     * Если массив заполнен, его размер увеличивается вдвое.
     *
     * @param value целое число для добавления
     */
    public void add(int value) {
        if (size == data.length) {
            int[] newData = new int[data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
        data[size++] = value;
    }

    /**
     * Возвращает элемент по указанному индексу.
     *
     * @param index индекс элемента (0 ≤ index < {@link #size()})
     * @return значение элемента
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return data[index];
    }

    /**
     * Удаляет элемент по указанному индексу.
     *
     * @param index индекс элемента для удаления (0 ≤ index < {@link #size()})
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        size--;
    }

    /**
     * Возвращает текущее количество элементов в контейнере.
     *
     * @return количество элементов
     */
    public int size() {
        return size;
    }
}
