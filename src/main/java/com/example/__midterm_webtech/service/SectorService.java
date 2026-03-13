package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.Sector;
import com.example.__midterm_webtech.model.District;
import com.example.__midterm_webtech.repository.SectorRepository;
import com.example.__midterm_webtech.repository.DistrictRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SectorService {

    @Autowired
    private SectorRepository sectorRepository;

    @Autowired
    private DistrictRepository districtRepository;

    public Sector saveSector(Sector sector, Long districtId) {
        District district = districtRepository.findById(districtId)
                .orElseThrow(() -> new RuntimeException("District not found with id: " + districtId));
        sector.setDistrict(district);
        return sectorRepository.save(sector);
    }

    public List<Sector> getAllSectors() {
        return sectorRepository.findAll();
    }

    public Sector getSectorById(Long id) {
        return sectorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sector not found with id: " + id));
    }
}
