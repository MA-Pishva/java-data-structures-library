package heap;

public interface MyHeap<E> {
    public void insert(E value);
    public E remove();
    public boolean isFull();
    public int size();
    public boolean isEmpty();
}
