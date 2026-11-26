package stack;

public interface MyStack<E> {
    public boolean isEmpty();
    public void push(E x) throws StackOverflowError;
    public E pop() throws StackUnderFlowError;
    public E peek();
    public int count();
}
