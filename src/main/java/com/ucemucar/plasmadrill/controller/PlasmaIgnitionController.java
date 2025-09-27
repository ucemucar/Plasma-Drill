package com.ucemucar.plasmadrill.controller;

import com.ucemucar.plasmadrill.service.PlasmaIgnitionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/plasma")
@RequiredArgsConstructor
@Slf4j
public class PlasmaIgnitionController {

    private final PlasmaIgnitionService ignitionService;

    @PostMapping("/ignite")
    public ResponseEntity<String> igniteReactor(@RequestParam int recordCount) {

        log.info("🚀 Bulk plasma ignition sequence initiated for {} targets", recordCount);

        ignitionService.igniteTargets(recordCount);

        log.info("⚡ Bulk ignition completed! {} targets materialized", recordCount);

        return ResponseEntity.status(HttpStatus.CREATED)
                .header("X-Plasma-Status", "BULK_IGNITED")
                .header("X-Targets-Created", String.valueOf(recordCount))
                .body("🎯 Bulk plasma ignition completed! " + recordCount + " targets successfully materialized");
    }
}