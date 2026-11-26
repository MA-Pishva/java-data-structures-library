package stack;

public class MultipleStacks<E> {
    private E[] _items;
    private int _size1;
    private int _size2;
    private int _top1;
    private int _top2;

    public MultipleStacks(int size1, int size2) {
        _size1 = size1;
        _size2 = size2;
        _top1 = _top2 = -1;
        _items = (E[]) new Object[_size1 + _size2];
    }

    public boolean isEmpty() {
        return _top1 == -1 && _top2 == -1;
    }

    public void pushStack1(E x) throws StackOverflowError {
        if (isStack1Full())
            throw new StackOverflowError();
        _items[++_top1] = x;
    }

    public E popStack1() throws StackUnderFlowError {
        if (isStack1Empty())
            throw new StackUnderFlowError();
        return _items[_top1--];
    }

    public E peekStack1() {
        if (isStack1Empty())
            throw new StackUnderFlowError();
        return _items[_top1];
    }

    public void pushStack2(E x) throws StackOverflowError {
        if (isStack2Full())
            throw new StackOverflowError();
        _items[++_top2 + _size1] = x;
    }

    public E popStack2() throws StackUnderFlowError {
        if (isStack2Empty())
            throw new StackUnderFlowError();
        return _items[_top2-- + _size1];
    }

    public E peekStack2() {
        if (isStack2Empty())
            throw new StackUnderFlowError();
        return _items[_top2 + _size1];
    }

    public int count() {
        return _top1 + _top2 + 2;
    }

    private boolean isStack1Full() {
        return _top1 == _size1 - 1;
    }

    private boolean isStack2Full() {
        return _top2 == _size2 - 1;
    }

    private boolean isStack1Empty() {
        return _top1 == -1;
    }

    private boolean isStack2Empty() {
        return _top2 == -1;
    }
}
