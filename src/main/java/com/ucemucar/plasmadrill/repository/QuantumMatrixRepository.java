package com.ucemucar.plasmadrill.repository;

import com.ucemucar.plasmadrill.model.entity.QuantumMatrix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuantumMatrixRepository extends JpaRepository<QuantumMatrix, Long> {

}
