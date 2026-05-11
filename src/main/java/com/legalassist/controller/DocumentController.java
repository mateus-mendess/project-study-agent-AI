package com.legalassist.controller;

import com.legalassist.integration.dto.DocumentAnalyzeResponse;
import com.legalassist.integration.ai.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RequiredArgsConstructor
@RestController
@RequestMapping("/document")
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping("/analyze")
    public ResponseEntity<DocumentAnalyzeResponse> analyzeDocument(@RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok().body(documentService.analyzeDocument(file));
    }
}
