package com.partvault.dto;

public class BomItemResponse {

    private Long bomItemId;
    private Long componentPartId;
    private String componentPartNumber;
    private String componentName;
    private Integer quantity;

    public Long getBomItemId() {
        return bomItemId;
    }

    public void setBomItemId(Long bomItemId) {
        this.bomItemId = bomItemId;
    }

    public Long getComponentPartId() {
        return componentPartId;
    }

    public void setComponentPartId(Long componentPartId) {
        this.componentPartId = componentPartId;
    }

    public String getComponentPartNumber() {
        return componentPartNumber;
    }

    public void setComponentPartNumber(String componentPartNumber) {
        this.componentPartNumber = componentPartNumber;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
