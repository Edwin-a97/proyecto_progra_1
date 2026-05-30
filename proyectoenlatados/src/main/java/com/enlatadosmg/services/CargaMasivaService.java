package com.enlatadosmg.services;

import com.enlatadosmg.model.*;
import com.enlatadosmg.util.DataStore;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CargaMasivaService {

    private final UsuarioService usuarioService = new UsuarioService();
    private final ClienteService clienteService = new ClienteService();
    private final RepartidorService repartidorService = new RepartidorService();
    private final VehiculoService vehiculoService = new VehiculoService();

    public String cargarUsuarios(MultipartFile file) throws IOException {
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                if (primera) {
                    primera = false;
                    continue;
                }

                String[] datos = linea.split(";");
                if (datos.length < 4) {
                    errores.add("Fila inválida: " + linea);
                    continue;
                }

                try {
                    int id = Integer.parseInt(datos[0].trim());
                    String nombre = datos[1].trim();
                    String apellido = datos[2].trim();
                    String password = datos[3].trim();

                    usuarioService.crear(new Usuario(id, nombre, apellido, password));
                } catch (Exception e) {
                    errores.add("Error en fila: " + linea);
                }
            }
        }

        return errores.isEmpty()
                ? "Usuarios cargados correctamente"
                : "Usuarios cargados con errores: " + errores;
    }

    public String cargarClientes(MultipartFile file) throws IOException {
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                if (primera) {
                    primera = false;
                    continue;
                }

                String[] datos = linea.split(";");
                if (datos.length < 4) {
                    errores.add("Fila inválida: " + linea);
                    continue;
                }

                try {
                    int cui = Integer.parseInt(datos[0].trim());
                    String nombre = datos[1].trim();
                    String apellido = datos[2].trim();
                    String telefono = datos[3].trim();

                    clienteService.crear(new Cliente(cui, nombre, apellido, telefono, ""));
                } catch (Exception e) {
                    errores.add("Error en fila: " + linea);
                }
            }
        }

        return errores.isEmpty()
                ? "Clientes cargados correctamente"
                : "Clientes cargados con errores: " + errores;
    }

    public String cargarRepartidores(MultipartFile file) throws IOException {
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                if (primera) {
                    primera = false;
                    continue;
                }

                String[] datos = linea.split(";");
                if (datos.length < 5) {
                    errores.add("Fila inválida: " + linea);
                    continue;
                }

                try {
                    int cui = Integer.parseInt(datos[0].trim());
                    String nombre = datos[1].trim();
                    String apellido = datos[2].trim();
                    String licencia = datos[3].trim();
                    String telefono = datos[4].trim();

                    repartidorService.crear(new Repartidor(cui, nombre, apellido, licencia, telefono));
                } catch (Exception e) {
                    errores.add("Error en fila: " + linea);
                }
            }
        }

        return errores.isEmpty()
                ? "Repartidores cargados correctamente"
                : "Repartidores cargados con errores: " + errores;
    }

    public String cargarVehiculos(MultipartFile file) throws IOException {
        List<String> errores = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                if (primera) {
                    primera = false;
                    continue;
                }

                String[] datos = linea.split(";");
                if (datos.length < 5) {
                    errores.add("Fila inválida: " + linea);
                    continue;
                }

                try {
                    String placa = datos[0].trim();
                    String marca = datos[1].trim();
                    String modelo = datos[2].trim();
                    String color = datos[3].trim();
                    int anio = Integer.parseInt(datos[4].trim());

                    vehiculoService.crear(new Vehiculo(placa, marca, modelo, color, anio));
                } catch (Exception e) {
                    errores.add("Error en fila: " + linea);
                }
            }
        }

        return errores.isEmpty()
                ? "Vehículos cargados correctamente"
                : "Vehículos cargados con errores: " + errores;
    }

    public String cargarAlmacen(int cantidad) {
        if (cantidad <= 0) {
            return "Cantidad inválida";
        }

        for (int i = 0; i < cantidad; i++) {
            DataStore.almacen.push(
                    new Caja(DataStore.correlativoCaja++, LocalDateTime.now())
            );
        }

        return "Almacén cargado con " + cantidad + " cajas";
    }
}