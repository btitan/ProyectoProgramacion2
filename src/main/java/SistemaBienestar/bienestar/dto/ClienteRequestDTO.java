package SistemaBienestar.bienestar.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequestDTO {
    @NotBlank(message = "Nombre completo es obligatorio")
    private String nombreCompleto;

    @NotBlank(message = "Identificador único es obligatorio")
    private String identificadorUnico;

    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    private LocalDate fechaNacimiento;

    private String telefono;

    @Email(message = "Correo electrónico inválido")
    private String email;
}
