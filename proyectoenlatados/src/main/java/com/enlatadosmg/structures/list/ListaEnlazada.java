package com.enlatadosmg.structures.list;

public class ListaEnlazada<T> {
    private Nodo<T> head;

    public void agregar(T data) {
        Nodo<T> nuevo = new Nodo<>(data);
        if (head == null) {
            head = nuevo;
        } else {
            Nodo<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = nuevo;
        }
    }

    public Nodo<T> getHead() {
        return head;
    }
}