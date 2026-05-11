package com.legalassist.mapper;

import com.legalassist.dto.request.ClientRequest;
import com.legalassist.dto.response.ClientResponse;
import com.legalassist.model.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    @Mapping(target = "address", source = "addressRequest")
    Client toClient(ClientRequest request);

    @Mapping(target = "addressResponse", source = "address")
    ClientResponse toClientResponse(Client client);
}
