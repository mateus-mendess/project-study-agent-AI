package com.legalassist.integration.dto;

import java.util.List;

public record DocumentAnalyzeResponse(
        String summary,
        List<String> main_points,
        List<String> attention_points
) {}
