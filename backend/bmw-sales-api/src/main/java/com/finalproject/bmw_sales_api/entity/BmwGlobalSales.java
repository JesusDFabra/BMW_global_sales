package com.finalproject.bmw_sales_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "bmw_global_sales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BmwGlobalSales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "year", nullable = false)
    private Integer year;

    @Column(name = "month", nullable = false)
    private Integer month;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_fk", nullable = false)
    private Region region;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_fk", nullable = false)
    private Modelo modelo;

    @Column(name = "units_sold", nullable = false)
    private Integer unitsSold;

    @Column(name = "avg_price", precision = 19, scale = 2)
    private BigDecimal avgPrice;

    @Column(name = "revenue", precision = 19, scale = 2)
    private BigDecimal revenue;

    @Column(name = "gdp_growth")
    private Float gdpGrowth;
}
