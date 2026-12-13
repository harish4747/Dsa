public interface LinkedListInterface<T> {
    void addFirst(T val);
    void addLast(T val);
    void add(int index,T val);

    T getFirst();
    T getLast();
    T getIndex();

    T set(int index, T val);

    T removeFirst();
    T removeLast();
    T remove(int index);

    boolean contains(Object val);
    int indexOf(Object val);
    int lastIndexOf(Object val);

    int size();
    int isEmpty();
    void clear();

}
