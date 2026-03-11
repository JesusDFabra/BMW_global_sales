package com.finalproject.bmw_sales_api.controller;

import com.finalproject.bmw_sales_api.dto.BmwGlobalSalesDto;
import com.finalproject.bmw_sales_api.dto.ModeloDto;
import com.finalproject.bmw_sales_api.dto.RegionDto;
import com.finalproject.bmw_sales_api.service.BmwSalesService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class BmwSalesController {

    private final BmwSalesService bmwSalesService;

    @GetMapping("/sales")
    public ResponseEntity<Page<BmwGlobalSalesDto>> getSales(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Long regionId,
            @RequestParam(required = false) Long modeloId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<BmwGlobalSalesDto> result = bmwSalesService.findSales(year, month, regionId, modeloId, page, size);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/regions")
    public ResponseEntity<List<RegionDto>> getRegions() {
        return ResponseEntity.ok(bmwSalesService.findAllRegions());
    }

    @GetMapping("/modelos")
    public ResponseEntity<List<ModeloDto>> getModelos() {
        return ResponseEntity.ok(bmwSalesService.findAllModelos());
    }

    @GetMapping("/years")
    public ResponseEntity<List<Integer>> getYears() {
        return ResponseEntity.ok(bmwSalesService.findAvailableYears());
    }
}
