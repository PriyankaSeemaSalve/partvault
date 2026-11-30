package com.partvault.dto;

import java.util.ArrayList;
import java.util.List;

public class BomTreeResponse {

    private Long partId;
    private String partNumber;
    private String name;
    private Integer quantity;

    private List<BomTreeResponse> children = new ArrayList<>();

    public Long getPartId() {
        return partId;
    }

    public void setPartId(Long partId) {
        this.partId = partId;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public List<BomTreeResponse> getChildren() {
        return children;
    }

    public void setChildren(List<BomTreeResponse> children) {
        this.children = children;
    }
}
