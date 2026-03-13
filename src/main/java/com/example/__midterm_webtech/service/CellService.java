package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.Cell;
import com.example.__midterm_webtech.model.Sector;
import com.example.__midterm_webtech.repository.CellRepository;
import com.example.__midterm_webtech.repository.SectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CellService {

    @Autowired
    private CellRepository cellRepository;

    @Autowired
    private SectorRepository sectorRepository;

    public Cell saveCell(Cell cell, Long sectorId) {
        Sector sector = sectorRepository.findById(sectorId)
                .orElseThrow(() -> new RuntimeException("Sector not found with id: " + sectorId));
        cell.setSector(sector);
        return cellRepository.save(cell);
    }

    public List<Cell> getAllCells() {
        return cellRepository.findAll();
    }

    public Cell getCellById(Long id) {
        return cellRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cell not found with id: " + id));
    }
}
