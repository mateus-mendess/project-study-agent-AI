package com.legalassist.controller;

import com.legalassist.dto.request.AttorneyRequest;
import com.legalassist.dto.response.AttorneyResponse;
import com.legalassist.service.AttorneyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/attorney")
public class AttorneyController {

    private final AttorneyService attorneyService;

    @PostMapping
    public ResponseEntity<AttorneyResponse> create(@RequestBody @Valid AttorneyRequest request) {
        AttorneyResponse response = attorneyService.save(request);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id()).toUri();

        return ResponseEntity.created(uri).body(response);
    }
}
