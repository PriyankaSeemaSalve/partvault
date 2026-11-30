package com.partvault.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.partvault.dto.BomItemRequest;
import com.partvault.dto.BomItemResponse;
import com.partvault.dto.BomQuantityRequest;
import com.partvault.dto.BomTreeResponse;
import com.partvault.dto.PartRequest;
import com.partvault.dto.WhereUsedResponse;
import com.partvault.entity.BomItem;
import com.partvault.entity.Part;
import com.partvault.service.PartService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/parts")
public class PartController {

    private final PartService partService;

    public PartController(PartService partService) {
        this.partService = partService;
    }

    @GetMapping
    public List<Part> getAllParts() {
        return partService.getAllParts();
    }

    @GetMapping("/{id}")
    public Part getPartById(@PathVariable Long id) {
        return partService.getPartById(id);
    }

    @PostMapping
    public Part createPart(@Valid @RequestBody PartRequest request) {
        return partService.createPart(request);
    }
     
    @PutMapping("/{id}")
    public Part updatePart(@PathVariable Long id, @Valid @RequestBody PartRequest request) {
        return partService.updatePart(id, request);
    }

    @DeleteMapping("/{id}")
    public void deletePart(@PathVariable Long id) {
        partService.deletePart(id);
    }

    @PostMapping("/{partId}/bom")
    public BomItem addBomItem(
        @PathVariable Long partId,
        @Valid @RequestBody BomItemRequest request) {

    return partService.addBomItem(partId, request);
    }

    @GetMapping("/{partId}/bom")
    public List<BomItemResponse> getBomItems(@PathVariable Long partId) {
        return partService.getBomItems(partId);
    }

    @DeleteMapping("/{partId}/bom/{bomItemId}")
    public void deleteBomItem(
            @PathVariable Long partId,
            @PathVariable Long bomItemId) {

        partService.deleteBomItem(partId, bomItemId);
    }

    @GetMapping("/{partId}/bom/tree")
    public BomTreeResponse getBomTree(@PathVariable Long partId) {
        return partService.getBomTree(partId);
    }

    @PutMapping("/{partId}/bom/{bomItemId}")
    public BomItem updateBomQuantity(
            @PathVariable Long partId,
            @PathVariable Long bomItemId,
            @Valid @RequestBody BomQuantityRequest request) {

        return partService.updateBomQuantity(
                bomItemId,
                request.getQuantity()
        );
    }

    @GetMapping("/{partId}/where-used")
    public List<WhereUsedResponse> getWhereUsed(@PathVariable Long partId){
        
        return partService.getWhereUsed(partId);
    }
}