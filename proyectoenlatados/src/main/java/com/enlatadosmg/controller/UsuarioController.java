package com.enlatadosmg.controller;

import com.enlatadosmg.model.LoginRequest;
import com.enlatadosmg.model.Usuario;
import com.enlatadosmg.services.GraphvizService;
import com.enlatadosmg.services.UsuarioService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    private UsuarioService service = new UsuarioService();
    private GraphvizService graphvizService = new GraphvizService();

    @PostMapping
    public String crear(@RequestBody Usuario usuario) {
        return service.crear(usuario);
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequest request) {
        Usuario usuario = service.login(request.getId(), request.getPassword());

        if (usuario == null) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }

        return usuario;
    }

    @GetMapping("/buscar/{id}")
    public Usuario buscar(@PathVariable int id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/reporte")
    public String reporte() {
        return service.generarReporte();
    }

    @GetMapping(value = "/reporte/imagen", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> reporteImagen() throws Exception {
        String dot = service.generarReporte();
        byte[] imagen = graphvizService.generarImagenDesdeDot(dot, "usuarios_lista");
        return ResponseEntity.ok(imagen);
    }
}