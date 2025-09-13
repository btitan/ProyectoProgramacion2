package SistemaBienestar.bienestar.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import SistemaBienestar.bienestar.repository.ClienteRepository;
import SistemaBienestar.bienestar.entity.Cliente;
import SistemaBienestar.bienestar.dto.ClienteRequestDTO;
import SistemaBienestar.bienestar.exception.DuplicateIdentifierException;
import java.util.List;

@Service
public class ClienteServiceImpl implements IClienteService {

    private final ClienteRepository repository;

    public ClienteServiceImpl(ClienteRepository repository) {
        this.repository = repository;
    }
    @Override
public List<Cliente> listarClientes() {
    return repository.findAll();
}


    @Override
    @Transactional
    public Cliente registrarCliente(ClienteRequestDTO dto) {
        repository.findByIdentificadorUnico(dto.getIdentificadorUnico())
                .ifPresent(c -> {
                    throw new DuplicateIdentifierException("El identificador único ya existe.");
                });

        Cliente cliente = new Cliente();
        cliente.setNombreCompleto(dto.getNombreCompleto());
        cliente.setIdentificadorUnico(dto.getIdentificadorUnico());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setTelefono(dto.getTelefono());
        cliente.setEmail(dto.getEmail());

        return repository.save(cliente);
    }
}
