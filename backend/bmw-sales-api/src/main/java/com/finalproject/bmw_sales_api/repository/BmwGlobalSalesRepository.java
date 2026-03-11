package com.finalproject.bmw_sales_api.repository;

import com.finalproject.bmw_sales_api.entity.BmwGlobalSales;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BmwGlobalSalesRepository extends JpaRepository<BmwGlobalSales, Long> {

    @Query("SELECT s FROM BmwGlobalSales s " +
           "JOIN FETCH s.region JOIN FETCH s.modelo " +
           "WHERE (:year IS NULL OR s.year = :year) " +
           "AND (:month IS NULL OR s.month = :month) " +
           "AND (:regionId IS NULL OR s.region.id = :regionId) " +
           "AND (:modeloId IS NULL OR s.modelo.id = :modeloId) " +
           "ORDER BY s.year DESC, s.month DESC")
    Page<BmwGlobalSales> findByFilters(
            @Param("year") Integer year,
            @Param("month") Integer month,
            @Param("regionId") Long regionId,
            @Param("modeloId") Long modeloId,
            Pageable pageable
    );

    @Query("SELECT DISTINCT s.year FROM BmwGlobalSales s ORDER BY s.year DESC")
    List<Integer> findDistinctYears();
}
