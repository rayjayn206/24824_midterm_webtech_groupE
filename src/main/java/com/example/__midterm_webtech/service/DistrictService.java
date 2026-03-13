package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.District;
import com.example.__midterm_webtech.model.Province;
import com.example.__midterm_webtech.repository.DistrictRepository;
import com.example.__midterm_webtech.repository.ProvinceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DistrictService {

    @Autowired
    private DistrictRepository districtRepository;

    @Autowired
    private ProvinceRepository provinceRepository;

    public District saveDistrict(District district, Long provinceId) {
        Province province = provinceRepository.findById(provinceId)
                .orElseThrow(() -> new RuntimeException("Province not found with id: " + provinceId));
        district.setProvince(province);
        return districtRepository.save(district);
    }

    public List<District> getAllDistricts() {
        return districtRepository.findAll();
    }

    public District getDistrictById(Long id) {
        return districtRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("District not found with id: " + id));
    }
}
