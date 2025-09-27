package com.ucemucar.plasmadrill.service;

import com.ucemucar.plasmadrill.model.entity.DrillTarget;
import com.ucemucar.plasmadrill.model.entity.PlasmaCore;
import com.ucemucar.plasmadrill.model.entity.QuantumMatrix;
import com.ucemucar.plasmadrill.repository.DrillTargetRepository;
import com.ucemucar.plasmadrill.repository.PlasmaCoreRepository;
import com.ucemucar.plasmadrill.repository.QuantumMatrixRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlasmaStormWorkerService {

    private final DrillTargetRepository drillTargetRepository;
    private final PlasmaCoreRepository plasmaCoreRepository;
    private final QuantumMatrixRepository quantumMatrixRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void updateAllTables(int updateCount) {
        List<DrillTarget> drillTargets = drillTargetRepository.findAll();
        List<PlasmaCore> plasmaCores = plasmaCoreRepository.findAll();
        List<QuantumMatrix> quantumMatrices = quantumMatrixRepository.findAll();

        if (drillTargets.isEmpty() || plasmaCores.isEmpty() || quantumMatrices.isEmpty()) return;

        for (int i = 0; i < updateCount; i++) {
            DrillTarget target = drillTargets.get(i % drillTargets.size());
            target.setDrillStatus("OBLITERATED_" + UUID.randomUUID().toString().substring(0, 4));
            target.setDestructionForce("ANNIHILATED");
            entityManager.merge(target);

            PlasmaCore core = plasmaCores.get(i % plasmaCores.size());
            core.setTemperature("OVERHEATED_" + UUID.randomUUID().toString().substring(0, 4));
            core.setFusionRate("CRITICAL_FUSION");
            entityManager.merge(core);

            QuantumMatrix matrix = quantumMatrices.get(i % quantumMatrices.size());
            matrix.setQuantumState("COLLAPSED_" + UUID.randomUUID().toString().substring(0, 4));
            matrix.setObserverEffect("DEVASTATED");
            entityManager.merge(matrix);
        }
    }

    @Transactional
    public void updateSingleTable(int updateCount) {
        List<DrillTarget> targets = drillTargetRepository.findAll();
        if (targets.isEmpty()) return;

        for (int i = 0; i < updateCount; i++) {
            DrillTarget target = targets.get(i % targets.size());
            target.setDrillStatus("FOCUSED_OBLITERATED_" + UUID.randomUUID().toString().substring(0, 4));
            target.setDestructionForce("CONCENTRATED_ANNIHILATION");
            entityManager.merge(target);
        }
    }

    @Transactional
    public void updateRelatedTables(int updateCount) {
        List<DrillTarget> drillTargets = drillTargetRepository.findAll();
        List<PlasmaCore> plasmaCores = plasmaCoreRepository.findAll();

        if (drillTargets.isEmpty() || plasmaCores.isEmpty()) return;

        for (int i = 0; i < updateCount; i++) {
            DrillTarget target = drillTargets.get(i % drillTargets.size());
            target.setDrillStatus("LINKED_OBLITERATED_" + UUID.randomUUID().toString().substring(0, 4));
            target.setDestructionForce("SYNCHRONIZED_ANNIHILATION");
            entityManager.merge(target);

            PlasmaCore core = plasmaCores.get(i % plasmaCores.size());
            core.setTemperature("SYNCHRONIZED_HEAT_" + UUID.randomUUID().toString().substring(0, 4));
            core.setFusionRate("LINKED_FUSION");
            entityManager.merge(core);
        }
    }
}