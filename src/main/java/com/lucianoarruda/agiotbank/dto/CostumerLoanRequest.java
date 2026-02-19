package com.lucianoarruda.agiotbank.dto;

import com.lucianoarruda.agiotbank.domain.Costumer;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record CostumerLoanRequest(@Min (value = 18)@NotNull Integer age,
                                  @CPF String cpf,
                                  @NotBlank String name,
                                  @Min(value = 1000)@NotNull Double income,
                                  @NotBlank String location) {

    public Costumer costumer(){
        return new Costumer(
                age,
                cpf,
                name,
                income,
                location
        );
    }

}
