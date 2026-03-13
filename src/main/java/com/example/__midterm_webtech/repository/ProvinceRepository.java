package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Province;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<Province, Long> {
    Optional<Province> findByName(String name);
    Optional<Province> findByCode(String code);
    boolean existsByName(String name);
}
