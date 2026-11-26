package queue;

public interface MyQueue<T> {
    public void add(T item) throws QueueOverflowException;
    public T delete() throws QueueUnderflowException;
    public T front() throws QueueUnderflowException;
    public boolean isEmpty();
    public int length();
}
