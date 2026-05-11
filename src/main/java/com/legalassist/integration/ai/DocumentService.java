package com.legalassist.integration.ai;

import com.legalassist.integration.dto.DocumentAnalyzeResponse;
import com.legalassist.exception.FileInvalidException;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class DocumentService {

    private static final Long MAX_SIZE = 20 * 1024 * 1024L;

    public DocumentAnalyzeResponse analyzeDocument(MultipartFile file) {
        validate(file);

        WebClient webClient = WebClient.builder()
                .baseUrl("http://localhost:8000")
                .build();

        return webClient.post()
                .uri("/api/documents/analyze")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData("file", file.getResource()))
                .retrieve()
                .bodyToMono(DocumentAnalyzeResponse.class)
                .block();
    }

    private void validate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new FileInvalidException("File is empty or not provided.");
        }

        if (file.getSize() > MAX_SIZE) {
            throw new FileInvalidException("File size exceeds 20MB limit.");
        }

        String contentType = file.getContentType();
        if (contentType == null ||
                (!contentType.equals("application/pdf")
                        && !contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))) {

            throw new FileInvalidException("Only PDF or DOCX files are allowed.");
       }
    }
}
