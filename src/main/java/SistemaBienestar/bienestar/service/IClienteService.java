package SistemaBienestar.bienestar.service;

import SistemaBienestar.bienestar.dto.ClienteRequestDTO;
import SistemaBienestar.bienestar.entity.Cliente;
import java.util.List;

public interface IClienteService {
    Cliente registrarCliente(ClienteRequestDTO dto);
    List<Cliente> listarClientes();
}
