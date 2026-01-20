package spring.boot.desafio.nubank.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContatosDTO {

    @NotBlank
    private String telefone;

    @NotBlank
    private String email;
    private Long clientesId;

}
