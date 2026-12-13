package dsa.stack;

import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.Objects;

public class MyStack<T> implements MyStackInterface<T>{

    private T[] arr;
    private int size;

    @SuppressWarnings("unchecked")
    public MyStack() {
        arr = (T[]) new Object[10];
    }

    @Override
    public T push(T item) {
        if(arr.length == size) {
            grow();
        }
        arr[size++] = item;
        return arr[size - 1];
    }

    @Override
    public T pop() {
        if(size == 0) {
            throw new EmptyStackException();
        } else {
            T popVal = arr[--size];
            arr[size] = null;
            return popVal;
        }
    }

    @Override
    public T peek() {
        if(empty()) {
            throw new EmptyStackException();
        } else {
            return arr[size - 1];
        }
    }

    @Override
    public boolean empty() {
        return size == 0;
    }

    @Override
    public int search(T o) {
        for(int i = size - 1; i >= 0; i--){
            if(Objects.equals(arr[i], o)) {
                return (size - i);
            }
        }
        return -1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void clear() {
        arr = (T[]) new Object[10];
        size = 0;
    }

    @SuppressWarnings("unchecked")
    private void grow(){
        arr = Arrays.copyOf(arr, arr.length * 2);
    }

    public void print() {
        System.out.print("[");
        for(int i = 0; i< size ; i++) {
            System.out.print(arr[i]);
            if(i != size -1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
}
