package com.ucemucar.plasmadrill.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "drill_target")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrillTarget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plasma_core_id")
    private PlasmaCore plasmaCore;

    @Column(name = "target_name")
    private String targetName;

    @Column(name = "coordinates")
    private String coordinates;

    @Column(name = "plasma_power")
    private String plasmaPower;

    @Column(name = "drill_status")
    private String drillStatus;

    @Column(name = "energy_signature")
    private String energySignature;

    @Column(name = "ignition_time")
    private String ignitionTime;

    @Column(name = "quantum_level")
    private String quantumLevel;

    @Column(name = "destruction_force")
    private String destructionForce;
}
