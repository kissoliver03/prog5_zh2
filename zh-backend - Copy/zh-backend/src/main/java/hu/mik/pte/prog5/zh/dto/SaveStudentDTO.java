package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveStudentDTO {
    private Long id;

    @NotBlank(message = "A hallgató neve nem lehet üres")
    private String name;

    @NotBlank(message = "Az e-mail cím nem lehet üres")
    @Email(message = "Érvényes e-mail címet adjon meg")
    private String email;
}
