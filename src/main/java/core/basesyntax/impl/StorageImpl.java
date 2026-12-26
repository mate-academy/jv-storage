package core.basesyntax.impl;

import core.basesyntax.Storage;

public class StorageImpl<K, V> implements Storage<K, V> {
    private static final int MAX_SIZE = 10;
    private int size;
    private K[] keys;
    private V[] values;

    public StorageImpl() {
        this.size = 0;
        this.keys = (K[]) new Object[MAX_SIZE];
        this.values = (V[]) new Object[MAX_SIZE];
    }

    @Override
    public void put(K key, V value) {
        for (int index = 0; index < size; index++) {
            if (keysEqual(key, keys[index])) {
                values[index] = value;
                return;
            }
        }
        keys[size] = key;
        values[size] = value;
        size++;
    }

    @Override
    public V get(K key) {
        for (int index = 0; index < size; index++) {
            if (keysEqual(key, keys[index])) {
                return values[index];
            }
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }

    private boolean keysEqual(K firstKey, K secondKey) {
        return firstKey == secondKey
                || (firstKey != null && firstKey.equals(secondKey));
    }
}
