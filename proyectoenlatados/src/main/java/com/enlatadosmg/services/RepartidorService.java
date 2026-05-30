package com.enlatadosmg.services;

import com.enlatadosmg.model.Repartidor;
import com.enlatadosmg.structures.queue.Cola;
import com.enlatadosmg.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class RepartidorService {

    public String crear(Repartidor repartidor) {
        DataStore.repartidores.enqueue(repartidor);
        return "Repartidor creado";
    }

    public List<Repartidor> listar() {
        List<Repartidor> lista = new ArrayList<>();
        Cola<Repartidor> aux = new Cola<>();

        Repartidor actual;

        while ((actual = DataStore.repartidores.dequeue()) != null) {
            lista.add(actual);
            aux.enqueue(actual);
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.repartidores.enqueue(actual);
        }

        return lista;
    }

    public String eliminar(int cui) {
        Cola<Repartidor> aux = new Cola<>();
        boolean eliminado = false;

        Repartidor actual;

        while ((actual = DataStore.repartidores.dequeue()) != null) {
            if (actual.getCui() != cui) {
                aux.enqueue(actual);
            } else {
                eliminado = true;
            }
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.repartidores.enqueue(actual);
        }

        return eliminado ? "Repartidor eliminado" : "Repartidor no encontrado";
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph Repartidores {\n");
        sb.append("rankdir=LR;\n");
        sb.append("node [shape=box, style=filled, fillcolor=lightgreen];\n");

        Cola<Repartidor> aux = new Cola<>();
        Repartidor actual;
        Repartidor anterior = null;

        while ((actual = DataStore.repartidores.dequeue()) != null) {
            sb.append("rep")
              .append(actual.getCui())
              .append(" [label=\"")
              .append(actual.getCui())
              .append("\\n")
              .append(actual.getNombre())
              .append(" ")
              .append(actual.getApellido())
              .append("\"];\n");

            if (anterior != null) {
                sb.append("rep")
                  .append(anterior.getCui())
                  .append(" -> rep")
                  .append(actual.getCui())
                  .append(";\n");
            }

            anterior = actual;
            aux.enqueue(actual);
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.repartidores.enqueue(actual);
        }

        sb.append("}");
        return sb.toString();
    }
}