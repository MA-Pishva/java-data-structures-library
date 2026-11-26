package queue;

public class PriorityQueue<T> {
    private T[][] _items;
    private int[] _front;
    private int[] _rear;
    private int[] _length;

    public PriorityQueue(int size, int maxPriority) {
        _items = (T[][]) new Object[maxPriority][size];
        _front = new int[maxPriority];
        _rear = new int[maxPriority];
        _length = new int[maxPriority];
        quantify(maxPriority);
    }

    private void quantify(int maxPriority) {
        for (int i = 0; i < maxPriority; i++) {
            _front[i] = _rear[i] = -1;
            _length[i] = 0;
        }
    }

    public void add(T item, int priority) throws Exception {
        if (maxPriority(priority))
            throw new Exception("Out of max priority!");
        if (isFull(priority))
            throw new QueueOverflowException();

        if (isEmpty(priority))
            _front[priority] = _rear[priority] = 0;
        else if (_rear[priority] == _items[priority].length - 1)
            _rear[priority] = 0;
        else
            _rear[priority]++;

        _items[priority][_rear[priority]] = item;
        _length[priority]++;
    }

    public T delete() {
        int priority = -1;
        for (int i = maxPriority() - 1; i >= 0; i--) {
            if (!isEmpty(i)) {
                priority = i;
                break;
            }
        }
        if (priority == -1)
            throw new QueueUnderflowException();

        T item = _items[priority][_front[priority]];
        if (_front[priority] == _rear[priority])
            _front[priority] = _rear[priority] = -1;
        else if (_front[priority] == _items[priority].length - 1)
            _front[priority] = 0;
        else
            _front[priority]++;
        _length[priority]--;

        return item;
    }

    public T front() {
        int priority = -1;
        for (int i = maxPriority() - 1; i >= 0; i--) {
            if (!isEmpty(i)) {
                priority = i;
                break;
            }
        }
        if (priority == -1)
            throw new QueueUnderflowException();

        return _items[priority][_front[priority]];
    }

    public boolean isEmpty(int priority) {
        return _length[priority] == 0;
    }

    public boolean isFull(int priority) {
        return _length[priority] == _items[priority].length;
    }

    public int length(int priority) throws Exception {
        if (maxPriority(priority))
            throw new Exception("Out of max priority!");

        return _length[priority];
    }

    public int maxPriority() {
        return _items.length;
    }

    private boolean maxPriority(int priority) {
        return priority > maxPriority();
    }
}
