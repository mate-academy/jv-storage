package core.basesyntax.impl;

import core.basesyntax.Storage;

public class StorageImpl<K, V> implements Storage<K, V> {
    private static final int CAPACITY = 10;

    private final K[] keys;
    private final V[] values;
    private int size;

    public StorageImpl() {
        keys = (K[]) new Object[CAPACITY];
        values = (V[]) new Object[CAPACITY];
        size = 0;
    }

    @Override
    public void put(K key, V value) {
        int index = findIndex(key);

        if (index != -1) {
            values[index] = value;
            return;
        }

        keys[size] = key;
        values[size] = value;
        size++;
    }

    @Override
    public V get(K key) {
        int index = findIndex(key);

        if (index != -1) {
            return values[index];
        }

        return null;
    }

    @Override
    public int size() {
        return size;
    }

    private int findIndex(K key) {
        for (int index = 0; index < size; index++) {
            if (key == null ? keys[index] == null : key.equals(keys[index])) {
                return index;
            }
        }

        return -1;
    }
}
