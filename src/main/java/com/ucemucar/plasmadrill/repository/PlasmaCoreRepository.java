package com.ucemucar.plasmadrill.repository;

import com.ucemucar.plasmadrill.model.entity.PlasmaCore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlasmaCoreRepository extends JpaRepository<PlasmaCore, Long> {

}
