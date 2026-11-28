
package core.basesyntax.impl;

import core.basesyntax.Storage;

public class StorageImpl<K, V> implements Storage<K, V> {
    private static final int MAX_SIZE = 10;

    private Object[] keys;
    private Object[] values;
    private int size;

    public StorageImpl() {
        keys = new Object[MAX_SIZE];
        values = new Object[MAX_SIZE];
        size = 0;
    }

    @Override
    public void put(K key, V value) {
        int index = findKeyIndex(key);

        if (index != -1) {
            values[index] = value;
            return;
        }

        if (size == MAX_SIZE) {
            throw new RuntimeException("Storage is full");
        }

        keys[size] = key;
        values[size] = value;
        size++;
    }

    @Override
    public V get(K key) {
        int index = findKeyIndex(key);

        if (index != -1) {
            return (V) values[index];
        }

        return null;
    }

    @Override
    public int size() {
        return size;
    }

    private int findKeyIndex(K key) {
        for (int index = 0; index < size; index++) {
            if (keys[index] == key
                    || (keys[index] != null && keys[index].equals(key))) {
                return index;
            }
        }

        return -1;
    }
}
