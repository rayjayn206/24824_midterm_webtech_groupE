package com.example.__midterm_webtech.controller;

import com.example.__midterm_webtech.model.Village;
import com.example.__midterm_webtech.service.VillageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/villages")
public class VillageController {

    @Autowired
    private VillageService villageService;

    @PostMapping
    public ResponseEntity<Village> saveVillage(@RequestBody Village village, @RequestParam Long cellId) {
        return new ResponseEntity<>(villageService.saveVillage(village, cellId), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Village>> getAllVillages() {
        return ResponseEntity.ok(villageService.getAllVillages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Village> getVillageById(@PathVariable Long id) {
        return ResponseEntity.ok(villageService.getVillageById(id));
    }
}
