package br.com.vitortheof.payflow.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDto {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 30, message = "Nome inválido: Deve ter entre 3 e 30 caracteres")
    private String name;

}
