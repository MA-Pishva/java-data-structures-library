package heap;

import java.util.List;

public class Heap<E extends Comparable<? super E>> implements MyHeap<E> {
    private E[] items;
    private int size;
    private int swapCount;

    public Heap(int capacity) {
        items = (E[]) new Comparable[capacity];
        size = 0;
    }

    public Heap(E[] values) {
        items = values.clone();
        size = items.length;
        swapCount = 0;

        for (int i = lastParentIndex(); i >= 0; i--)
            bubbleDown(i);
    }

    private int lastParentIndex() {
        return size / 2 - 1;
    }

    private void bubbleDown(int index) {
        int largest = largestChildIndex(index);

        while (index != largest) {
            swap(index, largest);
            index = largest;
            largest = largestChildIndex(index);
        }
    }

    private int largestChildIndex(int index) {
        int largest = index;

        if (hasLeftChild(index) && items[leftChildIndex(index)].compareTo(items[largest]) > 0)
            largest = leftChildIndex(index);
        if (hasRightChild(index) && items[rightChildIndex(index)].compareTo(items[largest]) > 0)
            largest = rightChildIndex(index);

        return largest;
    }

    private int rightChildIndex(int index) {
        return index * 2 + 2;
    }

    private boolean hasRightChild(int index) {
        return rightChildIndex(index) < size;
    }

    private int leftChildIndex(int index) {
        return index * 2 + 1;
    }

    private boolean hasLeftChild(int index) {
        return leftChildIndex(index) < size;
    }

    private void bubbleUp() {
        int index = size - 1;
        while (index > 0 && items[index].compareTo(items[parentIndex(index)]) > 0) {
            swap(index, parentIndex(index));
            index = parentIndex(index);
        }
    }

    private int parentIndex(int index) {
        return (index - 1) / 2;
    }

    private void swap(int first, int second) {
        E temp = items[first];
        items[first] = items[second];
        items[second] = temp;
        swapCount++;
    }

    public void insert(List<E> values) {
        swapCount = 0;

        for (E value : values)
            insert(value);
    }

    @Override
    public void insert(E value) {
        if (isFull())
            throw new IllegalStateException();

        items[size++] = value;
        bubbleUp();
    }

    @Override
    public E remove() {
        if (isEmpty())
            throw new IllegalStateException();

        E result = items[0];
        items[0] = items[--size];
        bubbleDown(0);

        return result;
    }

    @Override
    public boolean isFull() {
        return size == items.length;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    public int swapCount() {
        return swapCount;
    }
}
