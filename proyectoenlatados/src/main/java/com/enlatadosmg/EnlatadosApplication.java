package com.enlatadosmg;
import com.enlatadosmg.model.Usuario;
import com.enlatadosmg.services.UsuarioService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.enlatadosmg.model.*;
import com.enlatadosmg.util.DataStore;

@SpringBootApplication
public class EnlatadosApplication {

    public static void main(String[] args) {

        // 👤 CLIENTES
        DataStore.clientes.insert(1, new Cliente(1,"Juan","Perez","123","Zona 1"));

        // 🚚 REPARTIDORES
        DataStore.repartidores.enqueue(new Repartidor(1,"Carlos","Ramirez","A","111"));
        DataStore.repartidores.enqueue(new Repartidor(2,"Luis","Diaz","B","222"));

        // 🚗 VEHICULOS
        DataStore.vehiculos.enqueue(new Vehiculo("P123","Toyota","Hilux","Rojo",2020));
        DataStore.vehiculos.enqueue(new Vehiculo("P456","Nissan","Frontier","Azul",2022));

        // 📦 CAJAS
        for (int i = 1; i <= 10; i++) {
            DataStore.almacen.push(new Caja(i, java.time.LocalDateTime.now()));
        } new UsuarioService().crear(new Usuario(1, "Edwin", "Cerna", "1234"));
       

        SpringApplication.run(EnlatadosApplication.class, args);
    }
}