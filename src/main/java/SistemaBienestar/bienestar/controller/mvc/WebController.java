package SistemaBienestar.bienestar.controller.mvc;

import SistemaBienestar.bienestar.dto.ClienteRequestDTO;
import SistemaBienestar.bienestar.service.IClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final IClienteService clienteService;

    public WebController(IClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // Mostrar formulario
    @GetMapping("/registrar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cliente", new ClienteRequestDTO());
        return "registrar";
    }

    // Procesar formulario
    @PostMapping("/registrar")
    public String procesarFormulario(@ModelAttribute("cliente") ClienteRequestDTO cliente, Model model) {
        clienteService.registrarCliente(cliente);
        model.addAttribute("mensaje", "Cliente registrado con éxito");
        return "registrar";
    }
}
