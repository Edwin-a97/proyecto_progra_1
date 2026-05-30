package com.enlatadosmg.controller;

import com.enlatadosmg.model.Pedido;
import com.enlatadosmg.services.GraphvizService;
import com.enlatadosmg.services.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin("*")
public class PedidoController {

    private PedidoService service = new PedidoService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping
    public String crear(@RequestParam int cui,
                        @RequestParam String origen,
                        @RequestParam String destino,
                        @RequestParam int cajas) {
        return service.crearPedido(cui, origen, destino, cajas);
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @PostMapping("/completar/{id}")
    public String completar(@PathVariable int id) {
        return service.completarPedido(id);
    }

    @GetMapping("/reporte")
    public String reporte() {
        return service.generarDot();
    }

    @GetMapping(value = "/reporte/imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> reporteImagen() throws Exception {
        String dot = service.generarDot();
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "pedidos_lista");
        return ResponseEntity.ok(imagen);
    }
}