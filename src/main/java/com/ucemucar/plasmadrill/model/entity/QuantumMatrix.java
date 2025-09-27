package com.ucemucar.plasmadrill.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "quantum_matrix")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuantumMatrix {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matrix_code")
    private String matrixCode;

    @Column(name = "dimension_level")
    private String dimensionLevel;

    @Column(name = "particle_density")
    private String particleDensity;

    @Column(name = "wave_frequency")
    private String waveFrequency;

    @Column(name = "quantum_state")
    private String quantumState;

    @Column(name = "entanglement_status")
    private String entanglementStatus;

    @Column(name = "superposition_value")
    private String superpositionValue;

    @Column(name = "collapse_probability")
    private String collapseProbability;

    @Column(name = "observer_effect")
    private String observerEffect;
}
