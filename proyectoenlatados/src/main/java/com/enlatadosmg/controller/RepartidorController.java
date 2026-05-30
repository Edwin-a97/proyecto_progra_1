package com.enlatadosmg.controller;

import com.enlatadosmg.model.Repartidor;
import com.enlatadosmg.services.GraphvizService;
import com.enlatadosmg.services.RepartidorService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repartidores")
@CrossOrigin("*")
public class RepartidorController {

    private RepartidorService service = new RepartidorService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping
    public String crear(@RequestBody Repartidor repartidor) {
        return service.crear(repartidor);
    }

    @GetMapping
    public List<Repartidor> listar() {
        return service.listar();
    }

    @DeleteMapping("/{cui}")
    public String eliminar(@PathVariable int cui) {
        return service.eliminar(cui);
    }

    @GetMapping("/reporte")
    public String reporte() {
        return service.generarReporte();
    }

    @GetMapping(value = "/reporte/imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> reporteImagen() throws Exception {
        String dot = service.generarReporte();
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "repartidores_cola");
        return ResponseEntity.ok(imagen);
    }
}