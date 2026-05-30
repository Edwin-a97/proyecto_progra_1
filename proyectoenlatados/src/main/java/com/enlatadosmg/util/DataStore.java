package com.enlatadosmg.util;

import com.enlatadosmg.model.*;
import com.enlatadosmg.structures.avl.AVLTree;
import com.enlatadosmg.structures.list.ListaEnlazada;
import com.enlatadosmg.structures.queue.Cola;
import com.enlatadosmg.structures.stack.Pila;

public class DataStore {

    public static ListaEnlazada<Usuario> usuarios = new ListaEnlazada<>();
    public static AVLTree<Cliente> clientes = new AVLTree<>();
    public static Cola<Repartidor> repartidores = new Cola<>();
    public static Cola<Vehiculo> vehiculos = new Cola<>();
    public static Pila<Caja> almacen = new Pila<>();

    // 🔥 correlativo global único para cajas
    public static int correlativoCaja = 1;
}