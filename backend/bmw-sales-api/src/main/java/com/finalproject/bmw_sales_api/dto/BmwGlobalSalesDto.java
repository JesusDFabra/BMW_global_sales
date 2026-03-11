package com.finalproject.bmw_sales_api.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BmwGlobalSalesDto {

    private Long id;
    private Integer year;
    private Integer month;
    private Long regionId;
    private String regionNombre;
    private Long modeloId;
    private String modeloNombre;
    private Integer unitsSold;
    private BigDecimal avgPrice;
    private BigDecimal revenue;
    private Float gdpGrowth;
}
