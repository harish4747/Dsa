package dsa.arraylist;

import java.util.Arrays;
import java.util.Objects;

public class DynamicArray<T> implements DynamicArrayInterface<T> {

    private T [] arr;
    private int size;

    @SuppressWarnings("unchecked")
    public DynamicArray() {
        this.arr = (T[]) new Object [5];
    }

    @SuppressWarnings("unchecked")
    public DynamicArray(int initialCapacity) {
        if(initialCapacity < 0) throw new IllegalArgumentException("Negative values can't accept");
        this.arr = (T[]) new Object [initialCapacity];
    }

    @Override
    public boolean add(T val) {
        if(size == arr.length) grow();
        arr[size++] = val;
        return true;
    }

    @Override
    public void add(int index, T val) {
        if(index < 0 || index > size) throw new IndexOutOfBoundsException("Array Capacity Exceded");
        if(size == arr.length) grow();
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = val;
        size++;
    }

    @Override
    public T set(int index, T val) {
        if(index < 0 || index >= size) throw new IndexOutOfBoundsException("Array Capacity Exceded");
        T oldValue = arr[index];
        arr[index] = val;
        return oldValue;
    }

    @Override
    public T get(int index) {
        if(index < 0 || index >= size) throw new IndexOutOfBoundsException("Array Capacity Exceded");
        return arr[index];
    }

    @Override
    public T remove(int index) {
        if(index < 0 || index >= size) throw new IndexOutOfBoundsException("Array Capacity Exceded");
        size--;
        T val = arr[index];
        for (int i = index; i < size; i++) {
            arr[i] = arr[i + 1];
        }
        arr[size] = null;
        return val;
    }

    @Override
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override
    public boolean remove(Object obj) {
        int index = indexOf(obj);

        if (index >= 0) {
            remove(index);
            return true;
        }

        return false;
    }

    @Override
    public int indexOf(Object obj) {
        for(int i = 0;i < size ; i++) {
            if(Objects.equals(arr[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object obj) {
        for(int i = size - 1; i >= 0; i--) {
            if(Objects.equals(arr[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean clear() {
        Arrays.fill(arr, 0, size, null);
        size = 0;
        return true;
    }

    @Override
    public String toString() {
        return Arrays.toString(arr);
    }

    @SuppressWarnings("unchecked")
    void grow(){
        int newCapacity = arr.length != 0 ? 2 * arr.length : 1;
        T [] newArray = (T[]) new Object [newCapacity];
        System.arraycopy(arr, 0, newArray, 0, arr.length);
        arr = newArray;
    }
}
