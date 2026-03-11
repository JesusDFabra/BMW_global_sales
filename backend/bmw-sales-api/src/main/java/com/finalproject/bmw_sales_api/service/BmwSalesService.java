package com.finalproject.bmw_sales_api.service;

import com.finalproject.bmw_sales_api.dto.BmwGlobalSalesDto;
import com.finalproject.bmw_sales_api.dto.ModeloDto;
import com.finalproject.bmw_sales_api.dto.RegionDto;
import com.finalproject.bmw_sales_api.entity.BmwGlobalSales;
import com.finalproject.bmw_sales_api.repository.BmwGlobalSalesRepository;
import com.finalproject.bmw_sales_api.repository.ModeloRepository;
import com.finalproject.bmw_sales_api.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BmwSalesService {

    private final BmwGlobalSalesRepository salesRepository;
    private final RegionRepository regionRepository;
    private final ModeloRepository modeloRepository;

    public Page<BmwGlobalSalesDto> findSales(Integer year, Integer month, Long regionId, Long modeloId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BmwGlobalSales> sales = salesRepository.findByFilters(year, month, regionId, modeloId, pageable);
        return sales.map(this::toDto);
    }

    public List<RegionDto> findAllRegions() {
        return regionRepository.findAllByOrderByNombreAsc().stream()
                .map(r -> RegionDto.builder().id(r.getId()).nombre(r.getNombre()).build())
                .collect(Collectors.toList());
    }

    public List<ModeloDto> findAllModelos() {
        return modeloRepository.findAllByOrderByNombreAsc().stream()
                .map(m -> ModeloDto.builder().id(m.getId()).nombre(m.getNombre()).build())
                .collect(Collectors.toList());
    }

    public List<Integer> findAvailableYears() {
        return salesRepository.findDistinctYears();
    }

    private BmwGlobalSalesDto toDto(BmwGlobalSales s) {
        return BmwGlobalSalesDto.builder()
                .id(s.getId())
                .year(s.getYear())
                .month(s.getMonth())
                .regionId(s.getRegion().getId())
                .regionNombre(s.getRegion().getNombre())
                .modeloId(s.getModelo().getId())
                .modeloNombre(s.getModelo().getNombre())
                .unitsSold(s.getUnitsSold())
                .avgPrice(s.getAvgPrice())
                .revenue(s.getRevenue())
                .gdpGrowth(s.getGdpGrowth())
                .build();
    }
}
