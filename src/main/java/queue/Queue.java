package queue;

public class Queue<T> implements MyQueue<T> {
    private T[] _items;
    private int _front;
    private int _rear;
    private int _length;

    public Queue(int size) {
        _items = (T[]) new Object[size];
        _front = _rear = -1;
        _length = 0;
    }

    @Override
    public void add(T item) throws QueueOverflowException {
        if (isFull())
            throw new QueueOverflowException();
        if (isEmpty())
            _front = _rear = 0;
        else if (_rear == _items.length - 1)
            _rear = 0;
        else
            _rear++;
        _items[_rear] = item;
        _length++;
    }

    private boolean isFull() {
        return _length == _items.length;
    }

    @Override
    public T delete() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();
        T item = _items[_front];
        if (_front == _rear)
            _front = _rear = -1;
        else if (_front == _items.length - 1)
            _front = 0;
        else
            _front++;
        _length--;
        return item;
    }

    @Override
    public T front() throws QueueUnderflowException {
        if (isEmpty())
            throw new QueueUnderflowException();
        return _items[_front];
    }

    @Override
    public boolean isEmpty() {
        return _length == 0;
    }

    @Override
    public int length() {
        return _length;
    }
}
