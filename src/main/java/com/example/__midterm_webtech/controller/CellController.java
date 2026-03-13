package com.example.__midterm_webtech.controller;

import com.example.__midterm_webtech.model.Cell;
import com.example.__midterm_webtech.service.CellService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cells")
public class CellController {

    @Autowired
    private CellService cellService;

    @PostMapping
    public ResponseEntity<Cell> saveCell(@RequestBody Cell cell, @RequestParam Long sectorId) {
        return new ResponseEntity<>(cellService.saveCell(cell, sectorId), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Cell>> getAllCells() {
        return ResponseEntity.ok(cellService.getAllCells());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cell> getCellById(@PathVariable Long id) {
        return ResponseEntity.ok(cellService.getCellById(id));
    }
}
