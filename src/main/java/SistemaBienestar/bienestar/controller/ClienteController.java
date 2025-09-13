package SistemaBienestar.bienestar.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import SistemaBienestar.bienestar.dto.ClienteRequestDTO;
import SistemaBienestar.bienestar.service.IClienteService;
import SistemaBienestar.bienestar.entity.Cliente;
import java.util.List;

import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final IClienteService clienteService;

    public ClienteController(IClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @GetMapping("/listar")
public ResponseEntity<List<Cliente>> listarClientes() {
    return ResponseEntity.ok(clienteService.listarClientes());
}


    @PostMapping("/registrar")
    public ResponseEntity<Map<String, String>> registrarCliente(@Valid @RequestBody ClienteRequestDTO dto) {
        Cliente nuevo = clienteService.registrarCliente(dto);
        String idFormateado = String.format("%06d", nuevo.getId()); // ejemplo: 000123
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Cliente registrado con éxito", "id", idFormateado));
    }
}
