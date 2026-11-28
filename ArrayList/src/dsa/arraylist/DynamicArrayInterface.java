package dsa.arraylist;

public interface DynamicArrayInterface<T> {
    boolean add(T val);
    void add(int index, T val);
    T set(int index, T val);
    T get(int i);
    T remove(int index);
    boolean contains(Object obj);
    boolean remove(Object obj);
    int indexOf(Object obj);
    int lastIndexOf(Object obj);
    int size();
    boolean isEmpty();
    boolean clear();
}
