package com.enlatadosmg.services;

import com.enlatadosmg.model.Caja;
import com.enlatadosmg.structures.stack.Pila;
import com.enlatadosmg.util.DataStore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AlmacenService {

    public String agregarCajas(int cantidad) {
        if (cantidad <= 0) {
            return "Cantidad inválida";
        }

        for (int i = 0; i < cantidad; i++) {
            Caja caja = new Caja(
                    DataStore.correlativoCaja++,
                    LocalDateTime.now()
            );
            DataStore.almacen.push(caja);
        }

        return "Se agregaron " + cantidad + " cajas al almacén";
    }

    public List<Caja> listar() {
        List<Caja> lista = new ArrayList<>();
        Pila<Caja> aux = new Pila<>();

        Caja actual;

        while ((actual = DataStore.almacen.pop()) != null) {
            lista.add(actual);
            aux.push(actual);
        }

        while ((actual = aux.pop()) != null) {
            DataStore.almacen.push(actual);
        }

        return lista;
    }

    public int totalCajas() {
        int total = 0;
        Pila<Caja> aux = new Pila<>();

        Caja actual;

        while ((actual = DataStore.almacen.pop()) != null) {
            total++;
            aux.push(actual);
        }

        while ((actual = aux.pop()) != null) {
            DataStore.almacen.push(actual);
        }

        return total;
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph Almacen {\n");
        sb.append("rankdir=TB;\n");
        sb.append("node [shape=box, style=filled, fillcolor=mistyrose];\n");

        Pila<Caja> aux = new Pila<>();
        Caja actual;
        Caja anterior = null;

        while ((actual = DataStore.almacen.pop()) != null) {
            sb.append("caja")
              .append(actual.getId())
              .append(" [label=\"Caja ")
              .append(actual.getId())
              .append("\\n")
              .append(actual.getFechaIngreso())
              .append("\"];\n");

            if (anterior != null) {
                sb.append("caja")
                  .append(anterior.getId())
                  .append(" -> caja")
                  .append(actual.getId())
                  .append(";\n");
            }

            anterior = actual;
            aux.push(actual);
        }

        while ((actual = aux.pop()) != null) {
            DataStore.almacen.push(actual);
        }

        sb.append("}");
        return sb.toString();
    }
}