package stack;

import java.util.Arrays;

public class Stack<E> implements MyStack<E> {
    private E[] _items;
    private int _size;
    private int _top;

    public Stack(int size) {
        _size = size;
        _top = -1;
        _items = (E[]) new Object[size];
    }

    @Override
    public boolean isEmpty() {
        return _top == -1;
    }

    @Override
    public void push(E x) throws StackOverflowError {
        if (isFull())
            throw new StackOverflowError();
        _items[++_top] = x;
    }

    private boolean isFull() {
        return _top == _size - 1;
    }

    @Override
    public E pop() throws StackUnderFlowError {
        if (isEmpty())
            throw new StackUnderFlowError();
        return _items[_top--];
    }

    @Override
    public E peek() {
        if (isEmpty())
            throw new StackUnderFlowError();
        return _items[_top];
    }

    @Override
    public int count() {
        return _top + 1;
    }

    @Override
    public String toString() {
        return Arrays.toString(_items);
    }
}
