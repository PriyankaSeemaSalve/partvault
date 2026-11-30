package com.partvault.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BomItemRequest {

    @NotNull
    private Long componentPartId;

    @NotNull
    @Min(1)
    private Integer quantity;

    public Long getComponentPartId() {
        return componentPartId;
    }

    public void setComponentPartId(Long componentPartId) {
        this.componentPartId = componentPartId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}