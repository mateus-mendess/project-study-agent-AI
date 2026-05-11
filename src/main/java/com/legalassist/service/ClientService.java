package com.legalassist.service;

import com.legalassist.dto.request.ClientRequest;
import com.legalassist.dto.response.ClientResponse;
import com.legalassist.exception.BusinessException;
import com.legalassist.mapper.ClientMapper;
import com.legalassist.model.entity.Attorney;
import com.legalassist.model.entity.Client;
import com.legalassist.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final AttorneyService attorneyService;

    @Transactional
    public ClientResponse save(ClientRequest request, UUID id) {
        validate(request);

        Attorney attorney = attorneyService.getAttorney(id);

        Client client = clientMapper.toClient(request);

        client.setAttorney(attorney);
        attorney.getClients().add(client);

        return clientMapper.toClientResponse(clientRepository.save(client));
    }

    private void validate(ClientRequest request) {
        if (clientRepository.existsByCpf(request.cpf())) {
            throw new BusinessException("CPF already registered in the system.");
        }
    }

}
