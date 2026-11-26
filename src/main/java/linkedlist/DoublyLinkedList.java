package linkedlist;

import java.util.NoSuchElementException;

public class DoublyLinkedList<E> implements MyLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public DoublyLinkedList() {
        head = new Node<>(null, null, null);
        tail = new Node<>(null, head, null);
        head.setNext(tail);
        size = 0;
    }

    private static class Node<E> {
        private E _data;
        private Node<E> _prev;
        private Node<E> _next;

        public Node(E _data, Node<E> _prev, Node<E> _next) {
            this._data = _data;
            this._prev = _prev;
            this._next = _next;
        }

        public E getData() {
            return _data;
        }

        public void setData(E _data) {
            this._data = _data;
        }

        public Node<E> getPrev() {
            return _prev;
        }

        public void setPrev(Node<E> _prev) {
            this._prev = _prev;
        }

        public Node<E> getNext() {
            return _next;
        }

        public void setNext(Node<E> _next) {
            this._next = _next;
        }
    }

    private void addBetween(E e, Node<E> prev, Node<E> next) {
        var node = new Node<>(e, prev, next);
        prev.setNext(node);
        next.setPrev(node);
        size++;
    }

    private Node<E> getNode(E e) {
        Node<E> c = head.getNext();
        while (c != tail) {
            if (c.getData().equals(e))
                return c;
            c = c.getNext();
        }
        return null;
    }

    private Node<E> getNode(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        Node<E> c = head.getNext();
        for (int i = 0; i < index; i++)
            c = c.getNext();

        return c;
    }

    private E remove(Node<E> node) {
        E data = node.getData();
        Node<E> p = node.getPrev();
        Node<E> q = node.getNext();
        p.setNext(q);
        q.setPrev(p);
        size--;

        return data;
    }

    @Override
    public void addLast(E e) {
        addBetween(e, tail.getPrev(), tail);
    }

    @Override
    public void add(int index, E element) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        Node<E> c = head.getNext();
        for (int i = 0; i < index; i++)
            c = c.getNext();

        addBetween(element, c, c.getNext());
    }

    @Override
    public void addFirst(E e) {
        addBetween(e, head, head.getNext());
    }

    @Override
    public void clear() {
        head.setNext(tail);
        tail.setPrev(head);
        size = 0;
    }

    @Override
    public E get(int index) throws IndexOutOfBoundsException {
        return getNode(index).getData();
    }

    @Override
    public E getFirst() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();

        return head.getNext().getData();
    }

    @Override
    public E getLast() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();

        return tail.getPrev().getData();
    }

    @Override
    public boolean contains(E e) {
        return getNode(e) != null;
    }

    @Override
    public int indexOf(E e) {
        Node<E> c = head.getNext();
        int index = 0;

        while (c != tail) {
            if (c.getData().equals(e))
                return index;

            c = c.getNext();
            index++;
        }
        return -1;
    }

    @Override
    public E remove(int index) throws IndexOutOfBoundsException {
        return remove(getNode(index));
    }

    @Override
    public boolean remove(E e) {
        Node<E> n = getNode(e);
        if (n == null)
            return false;
        remove(n);
        return true;
    }

    @Override
    public E removeFirst() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();

        return remove(head.getNext());
    }

    @Override
    public E removeLast() throws NoSuchElementException {
        if (isEmpty())
            throw new NoSuchElementException();

        return remove(tail.getPrev());
    }

    @Override
    public E set(int index, E e) throws IndexOutOfBoundsException {
        var node = getNode(index);
        E data = node.getData();
        node.setData(e);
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
}
