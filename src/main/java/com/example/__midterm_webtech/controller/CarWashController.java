package com.example.__midterm_webtech.controller;

import com.example.__midterm_webtech.model.*;
import com.example.__midterm_webtech.repository.*;
import com.example.__midterm_webtech.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CarWashController {

    @Autowired
    private ProvinceService provinceService;
    
    @Autowired
    private DistrictService districtService;
    
    @Autowired
    private SectorService sectorService;
    
    @Autowired
    private CellService cellService;
    
    @Autowired
    private VillageService villageService;

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("CarWash API is working!");
    }
}
