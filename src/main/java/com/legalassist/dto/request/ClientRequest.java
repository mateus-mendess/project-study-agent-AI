package com.legalassist.dto.request;

import com.legalassist.model.enums.MaritalStatusType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.br.CPF;

public record ClientRequest(
        @NotBlank
        @Pattern(regexp = "^[A-Za-zÀ-ÖØ-öø-ÿ ]{2,100}$",
                message = "invalid name.")
        String name,

        @NotBlank
        @CPF
        String cpf,

        @NotBlank
        @Pattern(regexp = "^[A-Za-zÀ-ÖØ-öø-ÿ ]{2,100}$",
                message = "invalid nationality.")
        String nationality,

        @NotNull
        MaritalStatusType maritalStatus,

        @NotBlank
        String work,

        AddressRequest addressRequest
) {}
