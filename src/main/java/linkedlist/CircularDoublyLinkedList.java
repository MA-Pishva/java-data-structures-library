package linkedlist;

import java.util.NoSuchElementException;

public class CircularDoublyLinkedList<E> implements MyLinkedList<E> {
    private Node<E> head;
    private int size;

    public CircularDoublyLinkedList() {
        head = new Node<>(null, null, null);
        head.setNext(head);
        head.setPrev(head);
        size = 0;
    }

    private static class Node<E> {
        private E _data;
        private Node<E> _prev;
        private Node<E> _next;

        public Node(E data, Node<E> prev, Node<E> next) {
            this._data = data;
            this._prev = prev;
            this._next = next;
        }

        public E getData() {
            return _data;
        }

        public void setData(E data) {
            this._data = data;
        }

        public Node<E> getPrev() {
            return _prev;
        }

        public void setPrev(Node<E> prev) {
            this._prev = prev;
        }

        public Node<E> getNext() {
            return _next;
        }

        public void setNext(Node<E> next) {
            this._next = next;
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
        while (c != head) {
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
        Node<E> c = new Node<>(e, head.getPrev(), head);
        head.getPrev().setNext(c);
        head.setPrev(c);
        size++;
    }

    @Override
    public void add(int index, E element) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        if (index == 0)
            addFirst(element);
        else if (index == size - 1)
            addLast(element);
        else {
            Node<E> c = head.getNext();
            for (int i = 0; i < index; i++)
                c = c.getNext();

            addBetween(element, c, c.getNext());
        }
    }

    @Override
    public void addFirst(E e) {
        addBetween(e, head, head.getNext());
    }

    @Override
    public void clear() {
        head = new Node<>(null, null, null);
        head.setNext(head);
        head.setPrev(head);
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

        return head.getPrev().getData();
    }

    @Override
    public boolean contains(E e) {
        return getNode(e) != null;
    }

    @Override
    public int indexOf(E e) {
        Node<E> c = head.getNext();
        int index = 0;

        while (c != head) {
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

        return remove(head.getPrev());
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
