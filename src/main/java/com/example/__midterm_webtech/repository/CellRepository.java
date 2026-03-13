package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Cell;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CellRepository extends JpaRepository<Cell, Long> {
    List<Cell> findBySector_Id(Long sectorId);
}
