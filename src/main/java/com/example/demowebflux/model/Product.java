package com.example.demowebflux.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table("products")
public class Product {
    @Id
    private Long id;
    @Column("product_number")
    private String productNumber;
    @Column("product_name")
    private String productName;
    @Column("product_type")
    private String productType;
    private String color;
    private double price;
    @Column("create_by")
    private String createBy;
    @Column("create_at")
    private LocalDateTime createAt;
    @Column("update_by")
    private String updateBy;
    @Column("update_at")
    private LocalDateTime updateAt;
}
