package com.enlatadosmg.structures.queue;

import com.enlatadosmg.structures.list.Nodo;

public class Cola<T> {
    private Nodo<T> front, rear;

    public void enqueue(T data) {
        Nodo<T> nuevo = new Nodo<>(data);
        if (rear == null) {
            front = rear = nuevo;
            return;
        }
        rear.next = nuevo;
        rear = nuevo;
    }

    public T dequeue() {
        if (front == null) return null;

        T data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return data;
    }

    public boolean isEmpty() {
        return front == null;
    }
}