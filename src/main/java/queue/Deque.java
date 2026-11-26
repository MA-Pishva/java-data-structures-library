package queue;

public class Deque<T> {
    private T[] _items;
    private int _left;
    private int _right;
    private int _length;

    public Deque(int size) {
        _items = (T[]) new Object[size];
        _left = _right = -1;
        _length = 0;
    }

    public void addFirst(T item) throws QueueOverflowException {
        if (isFull())
            throw new QueueOverflowException();
        if (isEmpty())
            _left = _right = 0;
        else if (_left == 0)
            shiftElementsRight();
        else
            _left--;
        _items[_left] = item;
        _length++;
    }

    private void shiftElementsRight() {
        for (int i = _right; i >= 0; i--)
            _items[i + 1] = _items[i];
        _right++;
    }

    public void addLast(T item) throws QueueOverflowException {
        if (isFull())
            throw new QueueOverflowException();
        if (isEmpty())
            _left = _right = 0;
        else if (_right == _items.length - 1)
            _right = 0;
        else
            _right++;
        _items[_right] = item;
        _length++;
    }

    public boolean isFull() {
        return _length == _items.length;
    }

    public T deleteFirst() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();

        T item = _items[_left];

        if (_left == _right)
            _left = _right = -1;
        else if (_left == _items.length - 1)
            _left = 0;
        else
            _left++;

        _length--;
        return item;
    }

    public T deleteLast() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();

        T item = _items[_right];

        if (_left == _right)
            _left = _right = -1;
        else if (_right == 0)
            _right = _items.length - 1;
        else
            _right--;

        _length--;
        return item;
    }

    public T first() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();
        return _items[_left];
    }

    public T last() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();
        return _items[_right];
    }

    public boolean isEmpty() {
        return _length == 0;
    }

    public int length() {
        return _length;
    }
}
