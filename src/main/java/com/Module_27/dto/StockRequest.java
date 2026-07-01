package com.Module_27.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequest {

    @Min(value = 1, message = "Quantity must be greater than zero")
    private Integer quantity;

}
