package com.partvault.dto;

import lombok.Data;

@Data
public class WhereUsedResponse {

    private Long partId;
    private String partNumber;
    private String name;
    private Integer quantity;
}
