
package core.basesyntax.impl;

import core.basesyntax.Storage;

public class StorageImpl<K, V> implements Storage<K, V> {

    private static final int MAX_SIZE = 10;

    private K[] keys;
    private V[] values;
    private int size;

    @SuppressWarnings("unchecked")
    public StorageImpl() {
        keys = (K[]) new Object[MAX_SIZE];
        values = (V[]) new Object[MAX_SIZE];
        size = 0;
    }

    @Override
    public void put(K key, V value) {
        int index = getIndex(key);

        if (index != -1) {
            values[index] = value;
            return;
        }

        if (size == MAX_SIZE) {
            return;
        }

        keys[size] = key;
        values[size] = value;
        size++;
    }

    @Override
    public V get(K key) {
        int index = getIndex(key);

        if (index == -1) {
            return null;
        }

        return values[index];
    }

    @Override
    public int size() {
        return size;
    }

    private int getIndex(K key) {
        for (int index = 0; index < size; index++) {
            if (key == null ? keys[index] == null : key.equals(keys[index])) {
                return index;
            }
        }
        return -1;
    }
}
