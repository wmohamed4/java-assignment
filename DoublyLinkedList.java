package partb;

import java.util.NoSuchElementException;


public class DoublyLinkedList<T> {

    private static class Node<T> {
        T data;
        Node<T> prev, next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addFirst(T data) {
        Node<T> n = new Node<>(data);
        if (head == null) {
            head = tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
        size++;
    }

    public void addLast(T data) {
        Node<T> n = new Node<>(data);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        size++;
    }

    public T removeFirst() {
        if (head == null) throw new NoSuchElementException("empty list");
        T val = head.data;
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
        size--;
        return val;
    }

    public T removeLast() {
        if (tail == null) throw new NoSuchElementException("empty list");
        T val = tail.data;
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
        size--;
        return val;
    }

    public void insertAt(int index, T data) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        if (index == 0) { addFirst(data); return; }
        if (index == size) { addLast(data); return; }
        Node<T> curr = nodeAt(index);
        Node<T> n = new Node<>(data);
        Node<T> prev = curr.prev;
        prev.next = n;
        n.prev = prev;
        n.next = curr;
        curr.prev = n;
        size++;
    }

    public T removeAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();
        Node<T> curr = nodeAt(index);
        T val = curr.data;
        Node<T> p = curr.prev, q = curr.next;
        p.next = q;
        q.prev = p;
        size--;
        return val;
    }

    public int find(T data) {
        int i = 0;
        for (Node<T> n = head; n != null; n = n.next, i++) {
            if ((data == null && n.data == null) || (data != null && data.equals(n.data))) {
                return i;
            }
        }
        return -1;
    }

    public void printForward() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> n = head; n != null; n = n.next) {
            sb.append(n.data);
            if (n.next != null) sb.append(" <-> ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    public void printBackward() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> n = tail; n != null; n = n.prev) {
            sb.append(n.data);
            if (n.prev != null) sb.append(" <-> ");
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    private Node<T> nodeAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index <= size / 2) {
            Node<T> n = head;
            for (int i = 0; i < index; i++) n = n.next;
            return n;
        } else {
            Node<T> n = tail;
            for (int i = size - 1; i > index; i--) n = n.prev;
            return n;
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        list.addLast(4);
        list.printForward();
        list.printBackward();

        list.insertAt(2, 99);
        list.printForward();
        System.out.println("find(99) = " + list.find(99));

        list.removeAt(2);
        list.printForward();
        System.out.println("removeFirst(): " + list.removeFirst());
        System.out.println("removeLast(): " + list.removeLast());
        list.printForward();
    }
}