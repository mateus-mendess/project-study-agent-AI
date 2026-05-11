package com.legalassist.dto.request;

import com.legalassist.model.enums.GenderType;
import com.legalassist.model.enums.MaritalStatusType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record AttorneyRequest(

        @NotBlank
        String name,

        @NotBlank
        String nationality,

        @NotNull
        GenderType gender,

        @NotNull
        MaritalStatusType maritalStatus,

        @NotBlank
        String oabNumber,

        @NotBlank
        String oabState,

        AddressRequest addressRequest
) {}
