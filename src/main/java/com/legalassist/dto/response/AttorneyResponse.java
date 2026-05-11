package com.legalassist.dto.response;

import java.util.UUID;

public record AttorneyResponse(
        UUID id,
        String name
) {}
