package com.legalassist.dto.response;

import com.legalassist.model.enums.MaritalStatusType;

import java.util.UUID;

public record ClientResponse(
        UUID id,

        String name,

        String cpf,

        String nationality,

        MaritalStatusType maritalStatus,

        String work,

        AttorneyResponse addressResponse
) {}
