package dsa.linkedliststack;

import dsa.stack.MyStackInterface;

import java.util.EmptyStackException;
import java.util.Objects;

public class MyLinkedListStack<T> implements MyStackInterface<T> {

    private Node<T> top;
    private int size;


    @Override
    public T push(T item) {
        if(top == null) {
            top = new Node<>(item);
            size++;
        } else {
            top = new Node<>(item, top);
            size++;
        }
        return top.getData();
    }

    @Override
    public T pop() {
        T popVal = null;
        if(top == null) {
            throw new EmptyStackException();
        } else {
            popVal = top.getData();
            top = top.getNext();
            size--;
        }
        return popVal;
    }

    @Override
    public T peek() {
        if(top == null) {
            throw new EmptyStackException();
        }
        return top.getData();
    }

    @Override
    public boolean empty() {
        return size == 0;
    }

    @Override
    public int search(T o) {
        if(top == null) {
            return -1;
        }

        Node<T> temp = top;
        int index = 0;

        while(temp != null) {
            if(Objects.equals(temp.getData(), o)) {
                return ++index;
            } else {
                index++;
            }
            temp = temp.getNext();
        }
        return -1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        top = null;
        size = 0;
    }

    public void print() {

        if(top == null) {
            System.out.print("[]");
            return;
        }

        Node<T> temp = top;
        while (temp != null) {
            System.out.print("[" + " " +  temp.getData() + " | " + temp.getNext() + ']');

            if(temp.getNext() != null) {
                System.out.print(" -> ");
            }
            temp = temp.getNext();
        }
    }
}
