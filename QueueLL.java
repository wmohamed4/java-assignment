package partc;

import java.util.NoSuchElementException;


public class QueueLL<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T d) { data = d; }
    }
    private Node<T> head, tail;
    private int size;

    public void enqueue(T data) {
        Node<T> n = new Node<>(data);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public T dequeue() {
        if (head == null) throw new NoSuchElementException("empty queue");
        T val = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return val;
    }

    public T peek() {
        if (head == null) throw new NoSuchElementException("empty queue");
        return head.data;
    }

    public boolean isEmpty() { return head == null; }
    public int size() { return size; }
}