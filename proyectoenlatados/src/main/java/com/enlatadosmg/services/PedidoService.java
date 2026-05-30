package com.enlatadosmg.services;

import com.enlatadosmg.model.*;
import com.enlatadosmg.structures.avl.AVLTree;
import com.enlatadosmg.structures.list.ListaEnlazada;
import com.enlatadosmg.structures.list.Nodo;
import com.enlatadosmg.structures.queue.Cola;
import com.enlatadosmg.structures.stack.Pila;
import com.enlatadosmg.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {

    private AVLTree<Cliente> clientes = DataStore.clientes;
    private Cola<Repartidor> repartidores = DataStore.repartidores;
    private Cola<Vehiculo> vehiculos = DataStore.vehiculos;
    private Pila<Caja> almacen = DataStore.almacen;

    private ListaEnlazada<Pedido> pedidos = new ListaEnlazada<>();

    private int contadorPedidos = 1;

    public String crearPedido(int cuiCliente, String origen, String destino, int cantidadCajas) {

        Cliente cliente = clientes.search(cuiCliente);
        if (cliente == null) {
            return "Cliente no existe";
        }

        Repartidor repartidor = repartidores.dequeue();
        Vehiculo vehiculo = vehiculos.dequeue();

        if (repartidor == null || vehiculo == null) {
            if (repartidor != null) {
                repartidores.enqueue(repartidor);
            }
            if (vehiculo != null) {
                vehiculos.enqueue(vehiculo);
            }
            return "No hay recursos disponibles";
        }

        ListaEnlazada<Caja> cajasPedido = new ListaEnlazada<>();

        for (int i = 0; i < cantidadCajas; i++) {
            Caja caja = almacen.pop();
            if (caja == null) {
                break;
            }
            cajasPedido.agregar(caja);
        }

        if (cajasPedido.getHead() == null) {
            repartidores.enqueue(repartidor);
            vehiculos.enqueue(vehiculo);
            return "No hay cajas disponibles en almacén";
        }

        Pedido pedido = new Pedido(
                contadorPedidos++,
                origen,
                destino,
                cliente,
                repartidor,
                vehiculo,
                cajasPedido
        );

        pedidos.agregar(pedido);

        return "Pedido creado";
    }

    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        Nodo<Pedido> temp = pedidos.getHead();

        while (temp != null) {
            lista.add(temp.data);
            temp = temp.next;
        }

        return lista;
    }

    public Pedido buscar(int id) {
        Nodo<Pedido> temp = pedidos.getHead();

        while (temp != null) {
            if (temp.data.getId() == id) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    public String completarPedido(int id) {
        Pedido pedido = buscar(id);

        if (pedido == null) {
            return "Pedido no encontrado";
        }

        if ("Completado".equalsIgnoreCase(pedido.getEstado())) {
            return "El pedido ya está completado";
        }

        pedido.completar();

        repartidores.enqueue(pedido.getRepartidor());
        vehiculos.enqueue(pedido.getVehiculo());

        return "Pedido completado";
    }

    public String generarDot() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph Pedidos {\n");
        sb.append("rankdir=LR;\n");
        sb.append("node [shape=box, style=filled, fillcolor=lightblue];\n");

        Nodo<Pedido> temp = pedidos.getHead();

        while (temp != null) {
            sb.append("pedido")
              .append(temp.data.getId())
              .append(" [label=\"Pedido ")
              .append(temp.data.getId())
              .append("\\n")
              .append(temp.data.getDepartamentoOrigen())
              .append(" -> ")
              .append(temp.data.getDepartamentoDestino())
              .append("\\nCajas: ")
              .append(temp.data.getNumeroCajas())
              .append("\\nEstado: ")
              .append(temp.data.getEstado())
              .append("\"];\n");

            if (temp.next != null) {
                sb.append("pedido")
                  .append(temp.data.getId())
                  .append(" -> pedido")
                  .append(temp.next.data.getId())
                  .append(";\n");
            }

            temp = temp.next;
        }

        sb.append("}");
        return sb.toString();
    }
}