package com.legalassist.repository;

import com.legalassist.model.entity.Attorney;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AttorneyRepository extends JpaRepository<Attorney, UUID> {
    Boolean existsByOabNumber(String oabNumber);

    Boolean existsByOabState(String oabState);
}
