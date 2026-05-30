package com.enlatadosmg.structures.stack;

import com.enlatadosmg.structures.list.Nodo;

public class Pila<T> {
    private Nodo<T> top;

    public void push(T data) {
        Nodo<T> nuevo = new Nodo<>(data);
        nuevo.next = top;
        top = nuevo;
    }

    public T pop() {
        if (top == null) return null;
        T data = top.data;
        top = top.next;
        return data;
    }
}