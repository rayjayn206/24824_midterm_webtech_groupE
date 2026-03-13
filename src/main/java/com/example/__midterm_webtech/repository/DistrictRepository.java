package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.District;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    List<District> findByProvince_Id(Long provinceId);
    boolean existsByName(String name);
}
