package linger.ds;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ResizableArray<T> implements Iterable<T>, Serializable {
    private Object[] elements;
    private int size;

    public ResizableArray() { this(10); }
    public ResizableArray(int capacity) {
        elements = new Object[Math.max(1, capacity)];
    }

    public void add(T element) {
        ensureCapacity(size + 1);
        elements[size++] = element;
    }

    public void add(int index, T element) {
        checkPosition(index);
        ensureCapacity(size + 1);
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) { checkElement(index); return (T) elements[index]; }

    @SuppressWarnings("unchecked")
    public T set(int index, T element) {
        checkElement(index);
        T old = (T) elements[index];
        elements[index] = element;
        return old;
    }

    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkElement(index);
        T old = (T) elements[index];
        int moved = size - index - 1;
        if (moved > 0) System.arraycopy(elements, index + 1, elements, index, moved);
        elements[--size] = null;
        return old;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { for (int i = 0; i < size; i++) elements[i] = null; size = 0; }

    public Object[] toArray() {
        Object[] copy = new Object[size];
        System.arraycopy(elements, 0, copy, 0, size);
        return copy;
    }

    private void ensureCapacity(int needed) {
        if (needed <= elements.length) return;
        Object[] bigger = new Object[elements.length * 2];
        System.arraycopy(elements, 0, bigger, 0, size);
        elements = bigger;
    }

    private void checkElement(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index: " + index);
    }
    private void checkPosition(int index) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException("Index: " + index);
    }

    @Override public Iterator<T> iterator() {
        return new Iterator<>() {
            int i = 0;
            public boolean hasNext() { return i < size; }
            public T next() { if (!hasNext()) throw new NoSuchElementException(); return get(i++); }
        };
    }
}
