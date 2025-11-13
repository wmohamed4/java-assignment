package partc;

import java.util.NoSuchElementException;


public class StackLL<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T d) { data = d; }
    }
    private Node<T> top;
    private int size;

    public void push(T data) {
        Node<T> n = new Node<>(data);
        n.next = top;
        top = n;
        size++;
    }

    public T pop() {
        if (top == null) throw new NoSuchElementException("empty stack");
        T val = top.data;
        top = top.next;
        size--;
        return val;
    }

    public T peek() {
        if (top == null) throw new NoSuchElementException("empty stack");
        return top.data;
    }

    public boolean isEmpty() { return top == null; }
    public int size() { return size; }
}