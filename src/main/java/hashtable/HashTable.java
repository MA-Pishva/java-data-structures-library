package hashtable;

import java.util.LinkedList;

public class HashTable<E> {

    private LinkedList<Entry<E>>[] entries;

    public HashTable() {
        this(5);
    }

    public HashTable(int capacity) {
        entries = new LinkedList[capacity];

        for (int i = 0; i < capacity; i++)
            entries[i] = new LinkedList<>();
    }

    public void put(int key, E value) {
        var entry = getEntry(key);

        if (entry != null)
            entry.value = value;
        else
            getBucket(key).addLast(new Entry<>(key, value));
    }

    public E get(int key) {
        Entry<E> entry = getEntry(key);
        if (entry == null)
            return null;

        return entry.value;
    }

    public void remove(int key) {
        Entry<E> entry = getEntry(key);
        if (entry == null)
            return;
        else
            getBucket(key).remove(entry);
    }

    private Entry<E> getEntry(int key) {
        var bucket = getBucket(key);

        for (Entry<E> entry : bucket)
            if (entry.key == key)
                return entry;

        return null;
    }

    private LinkedList<Entry<E>> getBucket(int key) {
        return entries[hash(key)];
    }

    private int hash(int key) {
        return key % entries.length;
    }

    private static class Entry<E> {
        private int key;
        private E value;

        public Entry(int key, E value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + "-" + value;
        }
    }
}
