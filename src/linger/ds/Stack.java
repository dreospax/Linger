package linger.ds;

import java.io.Serializable;
import java.util.NoSuchElementException;

public class Stack<T> implements Serializable {
    private static class Node<T> implements Serializable { T value; Node<T> next; Node(T v, Node<T> n){value=v;next=n;} }
    private Node<T> top;
    private int size;
    public void push(T item) { top = new Node<>(item, top); size++; }
    public T pop() { if (top == null) throw new NoSuchElementException(); T v=top.value; top=top.next; size--; return v; }
    public T peek() { if (top == null) throw new NoSuchElementException(); return top.value; }
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
    public void clear() { top=null; size=0; }
}
