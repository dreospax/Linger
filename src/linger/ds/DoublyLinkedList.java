package linger.ds;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedList<T> implements Iterable<T>, Serializable {
    public static class Node<T> implements Serializable {
        public T data;
        public Node<T> previous;
        public Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void add(T value) { add(size, value); }

    public void add(int index, T value) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        Node<T> node = new Node<>(value);
        if (size == 0) head = tail = node;
        else if (index == 0) {
            node.next = head; head.previous = node; head = node;
        } else if (index == size) {
            node.previous = tail; tail.next = node; tail = node;
        } else {
            Node<T> at = nodeAt(index);
            node.previous = at.previous; node.next = at;
            at.previous.next = node; at.previous = node;
        }
        size++;
    }

    public T get(int index) { return nodeAt(index).data; }
    public Node<T> getNode(int index) { return nodeAt(index); }

    public T remove(int index) {
        Node<T> n = nodeAt(index);
        if (n.previous != null) n.previous.next = n.next; else head = n.next;
        if (n.next != null) n.next.previous = n.previous; else tail = n.previous;
        size--; n.next = n.previous = null;
        return n.data;
    }

    public void moveUp(int index) {
        if (index <= 0 || index >= size) return;
        Node<T> current = nodeAt(index);
        T tmp = current.data; current.data = current.previous.data; current.previous.data = tmp;
    }

    public void moveDown(int index) {
        if (index < 0 || index >= size - 1) return;
        Node<T> current = nodeAt(index);
        T tmp = current.data; current.data = current.next.data; current.next.data = tmp;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public Node<T> getHead() { return head; }
    public Node<T> getTail() { return tail; }

    private Node<T> nodeAt(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index < size / 2) {
            Node<T> n = head;
            for (int i = 0; i < index; i++) n = n.next;
            return n;
        }
        Node<T> n = tail;
        for (int i = size - 1; i > index; i--) n = n.previous;
        return n;
    }

    @Override public Iterator<T> iterator() {
        return new Iterator<>() {
            Node<T> current = head;
            public boolean hasNext() { return current != null; }
            public T next() { if (current == null) throw new NoSuchElementException(); T v = current.data; current = current.next; return v; }
        };
    }
}
