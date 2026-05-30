package com.enlatadosmg.controller;

import com.enlatadosmg.model.Cliente;
import com.enlatadosmg.services.ClienteService;
import com.enlatadosmg.services.GraphvizService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin("*")
public class ClienteController {

    private ClienteService service = new ClienteService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping
    public String crear(@RequestBody Cliente cliente) {
        return service.crear(cliente);
    }

    @GetMapping("/{cui}")
    public Cliente obtener(@PathVariable int cui) {
        return service.obtener(cui);
    }

    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    @PutMapping("/{cui}")
    public String actualizar(@PathVariable int cui, @RequestBody Cliente cliente) {
        return service.actualizar(cui, cliente);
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
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "clientes_avl");
        return ResponseEntity.ok(imagen);
    }
}