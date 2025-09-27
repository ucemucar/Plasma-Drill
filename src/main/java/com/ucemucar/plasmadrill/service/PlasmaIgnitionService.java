package com.ucemucar.plasmadrill.service;

import com.ucemucar.plasmadrill.configurations.PlasmaConfig;
import com.ucemucar.plasmadrill.model.entity.DrillTarget;
import com.ucemucar.plasmadrill.model.entity.PlasmaCore;
import com.ucemucar.plasmadrill.model.entity.QuantumMatrix;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlasmaIgnitionService {

    private final EntityManager entityManager;

    private final PlasmaConfig plasmaConfig;

    @Transactional
    public void igniteTargets(int recordCount) {

        log.info("🔥 Initiating bulk plasma ignition for {} targets", recordCount);

        int processedRecords = 0;

        while (processedRecords < recordCount) {
            int currentBatchSize = Math.min(plasmaConfig.getBatchSize(), recordCount - processedRecords);

            List<DrillTarget> drillTargets = new ArrayList<>();
            List<PlasmaCore> plasmaCores = new ArrayList<>();
            List<QuantumMatrix> quantumMatrices = new ArrayList<>();

            for (int i = 0; i < currentBatchSize; i++) {

                PlasmaCore core = PlasmaCore.builder()
                        .coreName("CORE-" + UUID.randomUUID().toString().substring(0, 8))
                        .energyCapacity("HIGH_ENERGY")
                        .temperature("CRITICAL_TEMP")
                        .fusionRate("MAXIMUM_FUSION")
                        .build();
                plasmaCores.add(core);

                QuantumMatrix matrix = QuantumMatrix.builder()
                        .matrixCode("QM-" + UUID.randomUUID().toString().substring(0, 8))
                        .dimensionLevel("DIMENSION_X")
                        .particleDensity("DENSE_PARTICLES")
                        .waveFrequency("HIGH_FREQ")
                        .quantumState("SUPERPOSITION")
                        .entanglementStatus("ENTANGLED")
                        .superpositionValue("QUANTUM_VALUE")
                        .collapseProbability("LOW_COLLAPSE")
                        .observerEffect("OBSERVED")
                        .build();
                quantumMatrices.add(matrix);
            }

            for (PlasmaCore core : plasmaCores) {
                entityManager.persist(core);
            }
            entityManager.flush();

            for (int i = 0; i < currentBatchSize; i++) {
                DrillTarget target = DrillTarget.builder()
                        .plasmaCore(plasmaCores.get(i))
                        .targetName("TARGET-" + UUID.randomUUID().toString().substring(0, 8))
                        .coordinates("COORD_" + (processedRecords + i))
                        .plasmaPower("MAXIMUM_POWER")
                        .drillStatus("PLASMA_CHARGED")
                        .energySignature("SIG-" + UUID.randomUUID().toString().substring(0, 8))
                        .ignitionTime("NOW")
                        .quantumLevel("QUANTUM_LEVEL_5")
                        .destructionForce("DEVASTATING")
                        .build();
                drillTargets.add(target);
            }

            for (DrillTarget target : drillTargets) {
                entityManager.persist(target);
            }

            for (QuantumMatrix matrix : quantumMatrices) {
                entityManager.persist(matrix);
            }

            entityManager.flush();
            entityManager.clear();

            processedRecords += currentBatchSize;

            log.info("⚡ Processed {} / {} targets", processedRecords, recordCount);
        }

        log.info("🎯 Bulk plasma ignition completed! {} targets successfully materialized", recordCount);
    }
}