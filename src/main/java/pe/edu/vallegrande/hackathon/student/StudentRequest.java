package pe.edu.vallegrande.hackathon.student;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record StudentRequest(
        @NotBlank(message = "El DNI es obligatorio")
        @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 digitos")
        String dni,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre no debe superar 80 caracteres")
        @Pattern(regexp = "^[\\p{L} ]+$", message = "El nombre solo debe contener letras y espacios")
        String firstName,

        @NotBlank(message = "El apellido es obligatorio")
        @Size(max = 120, message = "El apellido no debe superar 120 caracteres")
        @Pattern(regexp = "^[\\p{L} ]+$", message = "El apellido solo debe contener letras y espacios")
        String lastName,

        @NotBlank(message = "La promocion es obligatoria")
        @Size(max = 20, message = "La promocion no debe superar 20 caracteres")
        @Pattern(regexp = "^[A-Za-z0-9-]+$", message = "La promocion solo debe contener letras, numeros y guion")
        String promotion,

        @NotNull(message = "La fecha es obligatoria")
        @PastOrPresent(message = "La fecha no puede estar en el futuro")
        LocalDate date
) {
}
