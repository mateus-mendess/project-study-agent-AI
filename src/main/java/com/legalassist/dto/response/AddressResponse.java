package com.legalassist.dto.response;

public record AddressResponse(
        String street,

        String number,

        String neighborhood,

        String complement,

        String city,

        String state,

        String zipCode
) {}
