package com.enlatadosmg.services;

import com.enlatadosmg.model.Cliente;
import com.enlatadosmg.structures.avl.NodoAVL;
import com.enlatadosmg.util.DataStore;

import java.util.ArrayList;
import java.util.List;

public class ClienteService {

    public String crear(Cliente cliente) {
        if (DataStore.clientes.search(cliente.getCui()) != null) {
            return "Cliente ya existe";
        }

        DataStore.clientes.insert(cliente.getCui(), cliente);
        return "Cliente creado";
    }

    public Cliente obtener(int cui) {
        return DataStore.clientes.search(cui);
    }

    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        recorrer(DataStore.clientes.getRoot(), lista);
        return lista;
    }

    private void recorrer(NodoAVL<Cliente> node, List<Cliente> lista) {
        if (node != null) {
            recorrer(node.left, lista);
            lista.add(node.data);
            recorrer(node.right, lista);
        }
    }

    public String actualizar(int cui, Cliente nuevo) {
        Cliente existente = DataStore.clientes.search(cui);

        if (existente == null) {
            return "Cliente no encontrado";
        }

        existente.setNombre(nuevo.getNombre());
        existente.setApellido(nuevo.getApellido());
        existente.setTelefono(nuevo.getTelefono());
        existente.setDireccion(nuevo.getDireccion());

        return "Cliente actualizado";
    }

    public String eliminar(int cui) {
        if (DataStore.clientes.search(cui) == null) {
            return "Cliente no existe";
        }

        DataStore.clientes.delete(cui);
        return "Cliente eliminado";
    }

    public String generarReporte() {
        return DataStore.clientes.generarDot();
    }
}