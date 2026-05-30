package com.enlatadosmg.structures.avl;

public class NodoAVL<T> {
    public int key;
    public T data;
    public int height;
    public NodoAVL<T> left;
    public NodoAVL<T> right;

    public NodoAVL(int key, T data) {
        this.key = key;
        this.data = data;
        this.height = 1;
    }
}