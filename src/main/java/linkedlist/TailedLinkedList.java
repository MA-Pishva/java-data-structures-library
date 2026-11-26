package linkedlist;

import java.util.NoSuchElementException;

public class TailedLinkedList<E> implements MyLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public TailedLinkedList() {
        head = tail = null;
        size = 0;
    }

    private static class Node<E> {
        private E _data;
        private Node<E> _next;

        public Node(E data) {
            this._data = data;
        }

        public Node(E data, Node<E> next) {
            this._data = data;
            this._next = next;
        }

        public E get_data() {
            return _data;
        }

        public void set_data(E _data) {
            this._data = _data;
        }

        public Node<E> get_next() {
            return _next;
        }

        public void set_next(Node<E> _next) {
            this._next = _next;
        }
    }

    @Override
    public void addLast(E e) {
        Node<E> newNode = new Node<>(e);
        if (isEmpty())
            head = newNode;
        else
            tail.set_next(newNode);
        tail = newNode;
        size++;
    }

    @Override
    public void add(int index, E element) throws IndexOutOfBoundsException {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();
        if (index == 0)
            addFirst(element);
        else if (index == size)
            addLast(element);
        else {
            Node<E> c = head;
            for (int i = 0; i < index - 1; i++)
                c = c.get_next();
            Node<E> newNode = new Node<>(element, c.get_next());
            c.set_next(newNode);
            size++;
        }
    }

    @Override
    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (isEmpty())
            tail = head;
        size++;
    }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }

    @Override
    public E get(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        if (index == size - 1)
            return getLast();
        Node<E> c = head;
        for (int i = 0; i < index; i++)
            c = c.get_next();
        return c.get_data();
    }

    @Override
    public E getFirst() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();
        return head.get_data();
    }

    @Override
    public E getLast() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();
        return tail.get_data();
    }

    @Override
    public boolean contains(E e) {
        Node<E> c = head;
        while (c != null) {
            if (c.get_data().equals(e))
                return true;
            c = c.get_next();
        }
        return false;
    }

    @Override
    public int indexOf(E e) {
        Node<E> c = head;
        int index = 0;
        while (c != null) {
            if (c.get_data().equals(e))
                return index;
            c = c.get_next();
            index++;
        }
        return -1;
    }

    @Override
    public E remove(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        if (index == 0)
            return removeFirst();
        if (index == size - 1)
            return removeLast();
        Node<E> c = head;
        for (int i = 0; i < index - 1; i++)
            c = c.get_next();
        E data = c.get_next().get_data();
        c.set_next(c.get_next().get_next());
        size--;
        return data;
    }

    @Override
    public boolean remove(E e) {
        var i = indexOf(e);
        if (i == -1)
            return false;
        remove(i);
        return true;
    }

    @Override
    public E removeFirst() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();
        E data = head.get_data();
        head = head.get_next();
        size--;
        if (size == 0)
            tail = null;
        return data;
    }

    @Override
    public E removeLast() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();
        if (size == 1)
            return removeFirst();
        else {
            Node<E> c = head;
            while (c.get_next().get_next() != null)
                c = c.get_next();
            E data = c.get_next().get_data();
            c.set_next(null);
            tail = c;
            size--;
            return data;
        }
    }

    @Override
    public E set(int index, E e) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        Node<E> c = head;
        for (int i = 0; i < index; i++)
            c = c.get_next();
        E data = c.get_data();
        c.set_data(e);
        return data;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public void concat(TailedLinkedList<E> list) {
        if (tail == null) {
            head = list.head;
            tail = list.tail;
            size = list.size;
            return;
        } else {
            tail.set_next(list.head);
            if (list.tail != null)
                tail = list.tail;
            size += list.size;
        }
    }
}
