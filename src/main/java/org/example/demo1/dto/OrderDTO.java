package org.example.demo1.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-16
 * @Description: 下单dto
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long productId;
    private Integer quantity;
    private BigDecimal price;
}
