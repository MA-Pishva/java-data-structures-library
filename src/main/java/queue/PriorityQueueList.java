package queue;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class PriorityQueueList<T> {
    private HashMap<Integer, List<T>> _items;
    private int _length;
    private int _firstPriority;

    public PriorityQueueList() {
        _items = new HashMap<>();
        _length = 0;
    }

    public void add(T item, int priority) {
        if (isEmpty())
            _firstPriority = priority;

        _items.putIfAbsent(priority, new LinkedList<>());
        _items.get(priority).add(item);
        _length++;
    }

    public T delete() {
        if (isEmpty())
            throw new QueueUnderflowException();

        int max = getMax();
        T item = _items.get(max).get(0);
        _items.get(max).remove(0);
        _length--;

        if (_items.get(max).isEmpty()) {
            if (max == _firstPriority)
                _firstPriority = newPriority(max);
            _items.remove(max);
        }

        return item;
    }

    private int newPriority(int priority) {
        int newPriority = 0;
        for (int key : _items.keySet())
            if (key != priority)
                newPriority = key;
        return newPriority;
    }

    public T front() {
        if (isEmpty())
            throw new QueueUnderflowException();

        int max = getMax();
        return _items.get(max).get(0);
    }

    private int getMax() {
        int max = _firstPriority;
        for (int key : _items.keySet()) {
            if (max < key)
                max = key;
        }
        return max;
    }

    public boolean isEmpty() {
        return _items.isEmpty();
    }

    public int length() {
        return _length;
    }
}
