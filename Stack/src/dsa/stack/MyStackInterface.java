package dsa.stack;

public interface MyStackInterface<T> {

    T push(T item);

    T pop();

    T peek();

    boolean empty();

    int search(T o);

    int size();

    void clear();

}
