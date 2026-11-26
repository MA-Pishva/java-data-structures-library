package linkedlist;

import java.util.NoSuchElementException;

public interface MyLinkedList<E> {
    void addLast(E e);
    void add(int index, E element) throws IndexOutOfBoundsException;
    void addFirst(E e);
    void clear();
    E get(int index) throws IndexOutOfBoundsException;
    E getFirst() throws NoSuchElementException;
    E getLast() throws NoSuchElementException;
    boolean contains(E e);
    int indexOf(E e);
    E remove(int index) throws IndexOutOfBoundsException;
    boolean remove(E e);
    E removeFirst() throws NoSuchElementException;
    E removeLast() throws NoSuchElementException;
    E set(int index, E e) throws IndexOutOfBoundsException;
    int size();
    boolean isEmpty();
}
