package com.finalproject.bmw_sales_api.repository;

import com.finalproject.bmw_sales_api.entity.Region;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegionRepository extends JpaRepository<Region, Long> {

    List<Region> findAllByOrderByNombreAsc();
}
