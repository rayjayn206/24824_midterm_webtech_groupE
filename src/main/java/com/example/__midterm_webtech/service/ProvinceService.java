package com.example.__midterm_webtech.service;

import com.example.__midterm_webtech.model.Province;
import com.example.__midterm_webtech.repository.ProvinceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProvinceService {

    @Autowired
    private ProvinceRepository provinceRepository;

    public Province saveProvince(Province province) {
        if (provinceRepository.existsByName(province.getName())) {
            throw new RuntimeException("Province '" + province.getName() + "' already exists!");
        }
        return provinceRepository.save(province);
    }

    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    public Province getProvinceById(Long id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Province not found with id: " + id));
    }
}
