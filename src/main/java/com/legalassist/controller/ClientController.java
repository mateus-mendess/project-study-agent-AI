package com.legalassist.controller;

import com.legalassist.dto.request.ClientRequest;
import com.legalassist.dto.response.ClientResponse;
import com.legalassist.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/client")
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/{id}")
    public ResponseEntity<ClientResponse> create(@RequestBody @Valid ClientRequest request, @PathVariable UUID id) {
        ClientResponse response = clientService.save(request, id);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id()).toUri();

        return ResponseEntity.created(uri).body(response);
    }
}
