package com.example.__midterm_webtech.repository;

import com.example.__midterm_webtech.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByEmail(String email);
    Page<Customer> findAll(Pageable pageable);
    
    @Query("SELECT c FROM Customer c WHERE c.village.cell.sector.district.province.name = :provinceName")
    List<Customer> findCustomersByProvinceName(@Param("provinceName") String provinceName);

    @Query("SELECT c FROM Customer c WHERE c.village.cell.sector.district.province.code = :provinceCode")
    List<Customer> findCustomersByProvinceCode(@Param("provinceCode") String provinceCode);
}
