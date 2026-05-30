package com.enlatadosmg.controller;

import com.enlatadosmg.model.Vehiculo;
import com.enlatadosmg.services.GraphvizService;
import com.enlatadosmg.services.VehiculoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehiculos")
@CrossOrigin("*")
public class VehiculoController {

    private VehiculoService service = new VehiculoService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping
    public String crear(@RequestBody Vehiculo vehiculo) {
        return service.crear(vehiculo);
    }

    @GetMapping
    public List<Vehiculo> listar() {
        return service.listar();
    }

    @DeleteMapping("/{placa}")
    public String eliminar(@PathVariable String placa) {
        return service.eliminar(placa);
    }

    @GetMapping("/reporte")
    public String reporte() {
        return service.generarReporte();
    }

    @GetMapping(value = "/reporte/imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> reporteImagen() throws Exception {
        String dot = service.generarReporte();
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "vehiculos_cola");
        return ResponseEntity.ok(imagen);
    }
}