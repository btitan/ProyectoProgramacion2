package SistemaBienestar.bienestar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import SistemaBienestar.bienestar.entity.Cliente;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByIdentificadorUnico(String identificadorUnico);
}
