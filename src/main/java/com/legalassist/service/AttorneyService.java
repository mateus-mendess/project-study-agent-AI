package com.legalassist.service;

import com.legalassist.dto.request.AttorneyRequest;
import com.legalassist.dto.response.AttorneyResponse;
import com.legalassist.exception.BusinessException;
import com.legalassist.exception.NotFoundException;
import com.legalassist.mapper.AttorneyMapper;
import com.legalassist.model.entity.Attorney;
import com.legalassist.repository.AttorneyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class AttorneyService {

    private final AttorneyRepository attorneyRepository;
    private final AttorneyMapper attorneyMapper;

    public Attorney getAttorney(UUID id) {
        return attorneyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Attorney not found."));
    }

    @Transactional
    public AttorneyResponse save(AttorneyRequest request) {
        validate(request);

        Attorney attorney = attorneyMapper.toAttorney(request);

        return attorneyMapper.toAttorneyResponse(
                attorneyRepository.save(attorney)
        );
    }

    private void validate(AttorneyRequest request) {
        if (attorneyRepository.existsByOabNumber(request.oabNumber()) &&
                attorneyRepository.existsByOabState(request.oabState())) {
            throw new BusinessException("OAB is already registered in the system.");
        }
    }
}
