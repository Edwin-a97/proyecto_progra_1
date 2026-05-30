package com.enlatadosmg.controller;

import com.enlatadosmg.model.Caja;
import com.enlatadosmg.services.AlmacenService;
import com.enlatadosmg.services.GraphvizService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/almacen")
@CrossOrigin("*")
public class AlmacenController {

    private AlmacenService service = new AlmacenService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping("/agregar")
    public String agregar(@RequestParam int cantidad) {
        return service.agregarCajas(cantidad);
    }

    @GetMapping
    public List<Caja> listar() {
        return service.listar();
    }

    @GetMapping("/total")
    public int total() {
        return service.totalCajas();
    }

    @GetMapping("/reporte")
    public String reporte() {
        return service.generarReporte();
    }

    @GetMapping(value = "/reporte/imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> reporteImagen() throws Exception {
        String dot = service.generarReporte();
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "almacen_pila");
        return ResponseEntity.ok(imagen);
    }
}