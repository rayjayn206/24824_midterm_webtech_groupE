package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Sector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SectorRepository extends JpaRepository<Sector, Long> {
    List<Sector> findByDistrict_Id(Long districtId);
}
