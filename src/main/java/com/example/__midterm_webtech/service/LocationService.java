package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.Location;
import com.example.__midterm_webtech.model.Village;
import com.example.__midterm_webtech.repository.LocationRepository;
import com.example.__midterm_webtech.repository.VillageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private VillageRepository villageRepository;

    public Location saveLocation(Location location, Long villageId) {
        Village village = villageRepository.findById(villageId)
                .orElseThrow(() -> new RuntimeException("Village not found with id: " + villageId));
        location.setVillage(village);
        return locationRepository.save(location);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Location getLocationById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found with id: " + id));
    }
}
