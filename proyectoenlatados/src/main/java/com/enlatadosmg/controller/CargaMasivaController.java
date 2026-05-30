package com.enlatadosmg.controller;

import com.enlatadosmg.services.CargaMasivaService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/carga")
@CrossOrigin("*")
public class CargaMasivaController {

    private final CargaMasivaService service = new CargaMasivaService();

    @PostMapping(value = "/usuarios", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String cargarUsuarios(@RequestParam("file") MultipartFile file) throws Exception {
        return service.cargarUsuarios(file);
    }

    @PostMapping(value = "/clientes", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String cargarClientes(@RequestParam("file") MultipartFile file) throws Exception {
        return service.cargarClientes(file);
    }

    @PostMapping(value = "/repartidores", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String cargarRepartidores(@RequestParam("file") MultipartFile file) throws Exception {
        return service.cargarRepartidores(file);
    }

    @PostMapping(value = "/vehiculos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String cargarVehiculos(@RequestParam("file") MultipartFile file) throws Exception {
        return service.cargarVehiculos(file);
    }

    @PostMapping("/almacen")
    public String cargarAlmacen(@RequestParam int cantidad) {
        return service.cargarAlmacen(cantidad);
    }
}