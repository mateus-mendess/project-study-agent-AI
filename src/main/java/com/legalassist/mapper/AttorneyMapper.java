package com.legalassist.mapper;

import com.legalassist.dto.request.AttorneyRequest;
import com.legalassist.dto.response.AttorneyResponse;
import com.legalassist.model.entity.Attorney;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AttorneyMapper {
    @Mapping(target = "address", source = "addressRequest")
    Attorney toAttorney(AttorneyRequest request);

    AttorneyResponse toAttorneyResponse(Attorney attorney);
}
