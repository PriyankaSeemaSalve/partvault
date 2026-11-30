package com.partvault.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BomItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "parent_part_id", nullable = false)
    private Part parentPart;

    @ManyToOne
    @JoinColumn(name = "component_part_id", nullable = false)
    private Part componentPart;

    private Integer quantity;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Part getParentPart() {
        return parentPart;
    }

    public void setParentPart(Part parentPart) {
        this.parentPart = parentPart;
    }

    public Part getComponentPart() {
        return componentPart;
    }

    public void setComponentPart(Part componentPart) {
        this.componentPart = componentPart;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
