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
@Table("orders")
public class Order {
    @Id
    private String id;
    @Column("order_id")
    private String orderId;
    @Column("customer_id")
    private Long customerId;
    @Column("product_id")
    private Long productId;
    private Integer quantity;
    @Column("create_by")
    private String createBy;
    @Column("create_at")
    private LocalDateTime createAt;
}
