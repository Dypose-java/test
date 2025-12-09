package tests.utils;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Arrays;

@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Box<K, V> {


    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2; // Увеличиваем в 2 раза (как Vector)

    private Object[] keys = new Object[DEFAULT_CAPACITY];
    private Object[] values = new Object[DEFAULT_CAPACITY];
    private int size = 0; // Текущее количество элементов

    public V getValueByKey(Object key) {
        for (int i = 0; i < size; i++) {
            if (keys[i] != null && keys[i].equals(key)) {
                return (V) values[i];
            }
        }
        return null;
    }

    public void add(K key, V value) {
        insertCapacity();
        if (key == null && value == null) throw new IllegalArgumentException("or null");
        keys[size] = key;
        values[size] = value;
        size++;
    }

    private void insertCapacity() {
        if (size == DEFAULT_CAPACITY) {
            int newCapacity = DEFAULT_CAPACITY * GROWTH_FACTOR;
            this.keys = Arrays.copyOf(keys, newCapacity);
            this.values = Arrays.copyOf(values, newCapacity);

            System.out.println("Массив увеличен на " + DEFAULT_CAPACITY / newCapacity);
        }
    }

}
