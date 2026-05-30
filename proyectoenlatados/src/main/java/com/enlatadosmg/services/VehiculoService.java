package com.enlatadosmg.services;

import com.enlatadosmg.model.Vehiculo;
import com.enlatadosmg.structures.queue.Cola;
import com.enlatadosmg.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class VehiculoService {

    public String crear(Vehiculo vehiculo) {
        DataStore.vehiculos.enqueue(vehiculo);
        return "Vehículo creado";
    }

    public List<Vehiculo> listar() {
        List<Vehiculo> lista = new ArrayList<>();
        Cola<Vehiculo> aux = new Cola<>();

        Vehiculo actual;

        while ((actual = DataStore.vehiculos.dequeue()) != null) {
            lista.add(actual);
            aux.enqueue(actual);
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.vehiculos.enqueue(actual);
        }

        return lista;
    }

    public String eliminar(String placa) {
        Cola<Vehiculo> aux = new Cola<>();
        boolean eliminado = false;

        Vehiculo actual;

        while ((actual = DataStore.vehiculos.dequeue()) != null) {
            if (!actual.getPlaca().equalsIgnoreCase(placa)) {
                aux.enqueue(actual);
            } else {
                eliminado = true;
            }
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.vehiculos.enqueue(actual);
        }

        return eliminado ? "Vehículo eliminado" : "Vehículo no encontrado";
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph Vehiculos {\n");
        sb.append("rankdir=LR;\n");
        sb.append("node [shape=box, style=filled, fillcolor=lightcyan];\n");

        Cola<Vehiculo> aux = new Cola<>();
        Vehiculo actual;
        Vehiculo anterior = null;

        while ((actual = DataStore.vehiculos.dequeue()) != null) {
            sb.append("veh")
              .append(actual.getPlaca().replace("-", "_"))
              .append(" [label=\"")
              .append(actual.getPlaca())
              .append("\\n")
              .append(actual.getMarca())
              .append(" ")
              .append(actual.getModelo())
              .append("\"];\n");

            if (anterior != null) {
                sb.append("veh")
                  .append(anterior.getPlaca().replace("-", "_"))
                  .append(" -> veh")
                  .append(actual.getPlaca().replace("-", "_"))
                  .append(";\n");
            }

            anterior = actual;
            aux.enqueue(actual);
        }

        while ((actual = aux.dequeue()) != null) {
            DataStore.vehiculos.enqueue(actual);
        }

        sb.append("}");
        return sb.toString();
    }
}