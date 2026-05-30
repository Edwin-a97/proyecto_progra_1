package com.enlatadosmg.services;

import com.enlatadosmg.model.Usuario;
import com.enlatadosmg.structures.list.Nodo;
import com.enlatadosmg.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    public String crear(Usuario usuario) {
        DataStore.usuarios.agregar(usuario);
        return "Usuario creado";
    }

    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        Nodo<Usuario> temp = DataStore.usuarios.getHead();

        while (temp != null) {
            lista.add(temp.data);
            temp = temp.next;
        }

        return lista;
    }

    public Usuario login(int id, String password) {
        Nodo<Usuario> temp = DataStore.usuarios.getHead();

        while (temp != null) {
            if (temp.data.getId() == id && temp.data.getPassword().equals(password)) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    public Usuario buscarPorId(int id) {
        Nodo<Usuario> temp = DataStore.usuarios.getHead();

        while (temp != null) {
            if (temp.data.getId() == id) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph Usuarios {\n");
        sb.append("rankdir=LR;\n");
        sb.append("node [shape=box, style=filled, fillcolor=lightyellow];\n");

        Nodo<Usuario> temp = DataStore.usuarios.getHead();

        while (temp != null) {
            sb.append("usuario")
              .append(temp.data.getId())
              .append(" [label=\"")
              .append(temp.data.getId())
              .append("\\n")
              .append(temp.data.getNombre())
              .append(" ")
              .append(temp.data.getApellido())
              .append("\"];\n");

            if (temp.next != null) {
                sb.append("usuario")
                  .append(temp.data.getId())
                  .append(" -> usuario")
                  .append(temp.next.data.getId())
                  .append(";\n");
            }

            temp = temp.next;
        }

        sb.append("}");
        return sb.toString();
    }
}