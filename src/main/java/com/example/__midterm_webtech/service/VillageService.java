package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.Village;
import com.example.__midterm_webtech.model.Cell;
import com.example.__midterm_webtech.repository.VillageRepository;
import com.example.__midterm_webtech.repository.CellRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VillageService {

    @Autowired
    private VillageRepository villageRepository;

    @Autowired
    private CellRepository cellRepository;

    public Village saveVillage(Village village, Long cellId) {
        Cell cell = cellRepository.findById(cellId)
                .orElseThrow(() -> new RuntimeException("Cell not found with id: " + cellId));
        village.setCell(cell);
        return villageRepository.save(village);
    }

    public List<Village> getAllVillages() {
        return villageRepository.findAll();
    }

    public Village getVillageById(Long id) {
        return villageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Village not found with id: " + id));
    }
}
