package com.ucemucar.plasmadrill.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plasma_core")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlasmaCore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "core_name")
    private String coreName;

    @Column(name = "energy_capacity")
    private String energyCapacity;

    @Column(name = "temperature")
    private String temperature;

    @Column(name = "fusion_rate")
    private String fusionRate;
}