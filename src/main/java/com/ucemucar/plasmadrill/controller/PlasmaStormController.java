package com.ucemucar.plasmadrill.controller;

import com.ucemucar.plasmadrill.service.PlasmaStormService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/storm")
@RequiredArgsConstructor
@Slf4j
public class PlasmaStormController {

    private final PlasmaStormService plasmaStormService;

    @PostMapping("/apocalypse")
    public ResponseEntity<String> unleashApocalypse(@RequestParam int plasmaCores, @RequestParam int devastationLevel) {

        log.info("🌍 Apocalypse unleashed! Cores: {}, Devastation: {}", plasmaCores, devastationLevel);

        plasmaStormService.executeParallelUpdates(plasmaCores, devastationLevel);

        return ResponseEntity.ok()
                .header("X-Plasma-Cores", String.valueOf(plasmaCores))
                .header("X-Devastation-Level", String.valueOf(devastationLevel))
                .header("X-Apocalypse-Status", "TOTAL_ANNIHILATION")
                .body("🔥 Universal apocalypse initiated! " + devastationLevel + " targets across all dimensions obliterated by " + plasmaCores + " plasma cores!");
    }

    @PostMapping("/synchronized-destruction")
    public ResponseEntity<String> launchSynchronizedDestruction(@RequestParam int plasmaCores, @RequestParam int devastationLevel) {

        log.info("🔗 Synchronized destruction activated! Cores: {}, Devastation: {}", plasmaCores, devastationLevel);

        plasmaStormService.executeRelatedTablesUpdate(plasmaCores, devastationLevel);

        return ResponseEntity.ok()
                .header("X-Plasma-Cores", String.valueOf(plasmaCores))
                .header("X-Devastation-Level", String.valueOf(devastationLevel))
                .header("X-Sync-Status", "LINKED_DEVASTATION")
                .body("⚡ Synchronized destruction complete! " + devastationLevel + " linked targets vaporized by " + plasmaCores + " synchronized cores!");
    }

    @PostMapping("/precision-strike")
    public ResponseEntity<String> executePrecisionStrike(@RequestParam int plasmaCores, @RequestParam int devastationLevel) {

        log.info("🎯 Precision strike launched! Cores: {}, Devastation: {}", plasmaCores, devastationLevel);

        plasmaStormService.executeSingleTableUpdate(plasmaCores, devastationLevel);

        return ResponseEntity.ok()
                .header("X-Plasma-Cores", String.valueOf(plasmaCores))
                .header("X-Devastation-Level", String.valueOf(devastationLevel))
                .header("X-Strike-Status", "SURGICAL_ANNIHILATION")
                .body("💥 Precision strike successful! " + devastationLevel + " focused targets eliminated by " + plasmaCores + " concentrated cores!");
    }
}