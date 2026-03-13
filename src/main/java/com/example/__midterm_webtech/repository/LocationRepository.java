package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByVillage_Id(Long villageId);
}
