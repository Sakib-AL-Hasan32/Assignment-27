package com.Module_27.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductResponse {

    private Long id;

    private String name;

    private Double price;

    private Integer quantity;

}
