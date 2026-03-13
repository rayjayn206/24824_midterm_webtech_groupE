package com.example.__midterm_webtech.controller;

import com.example.__midterm_webtech.model.Sector;
import com.example.__midterm_webtech.service.SectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sectors")
public class SectorController {

    @Autowired
    private SectorService sectorService;

    @PostMapping
    public ResponseEntity<Sector> saveSector(@RequestBody Sector sector, @RequestParam Long districtId) {
        return new ResponseEntity<>(sectorService.saveSector(sector, districtId), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Sector>> getAllSectors() {
        return ResponseEntity.ok(sectorService.getAllSectors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sector> getSectorById(@PathVariable Long id) {
        return ResponseEntity.ok(sectorService.getSectorById(id));
    }
}
