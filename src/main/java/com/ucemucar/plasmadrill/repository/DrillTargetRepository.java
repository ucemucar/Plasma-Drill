package com.ucemucar.plasmadrill.repository;

import com.ucemucar.plasmadrill.model.entity.DrillTarget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DrillTargetRepository extends JpaRepository<DrillTarget, Long> {

}
