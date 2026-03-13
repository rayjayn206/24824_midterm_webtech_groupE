package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Village;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VillageRepository extends JpaRepository<Village, Long> {
    List<Village> findByCell_Id(Long cellId);
}
