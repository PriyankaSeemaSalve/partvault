package com.partvault.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.partvault.dto.BomItemRequest;
import com.partvault.dto.BomItemResponse;
import com.partvault.dto.BomTreeResponse;
import com.partvault.dto.PartRequest;
import com.partvault.dto.WhereUsedResponse;
import com.partvault.entity.BomItem;
import com.partvault.entity.Part;
import com.partvault.repository.BomItemRepository;
import com.partvault.repository.PartRepository;

@Service
public class PartService {

    private final PartRepository partRepository;
    private final BomItemRepository bomItemRepository;

    public PartService(PartRepository partRepository,
                       BomItemRepository bomItemRepository) {
        this.partRepository = partRepository;
        this.bomItemRepository = bomItemRepository;
    }

    public List<Part> getAllParts() {
        return partRepository.findAll();
    }

    public Part createPart(PartRequest request) {

        Part part = new Part();

        part.setPartNumber(request.getPartNumber());
        part.setName(request.getName());
        part.setDescription(request.getDescription());
        part.setStatus(request.getStatus());

        return partRepository.save(part);
    }

    public Part getPartById(Long id) {
        return partRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Part not found with id: " + id));
    }

    public Part updatePart(Long id, PartRequest request) {

        Part existingPart = partRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Part not found with id: " + id));

        existingPart.setPartNumber(request.getPartNumber());
        existingPart.setName(request.getName());
        existingPart.setDescription(request.getDescription());
        existingPart.setStatus(request.getStatus());

        return partRepository.save(existingPart);
    }

    public void deletePart(Long id) {
        if (!partRepository.existsById(id)) {
            throw new RuntimeException(
                    "Part not found with id: " + id);
        }

        partRepository.deleteById(id);
    }

    public BomItem addBomItem(Long partId, BomItemRequest request) {

    Part parentPart = partRepository.findById(partId)
            .orElseThrow(() -> new RuntimeException(
                    "Part not found with id: " + partId));

    Part componentPart = partRepository.findById(request.getComponentPartId())
            .orElseThrow(() -> new RuntimeException(
                    "Component part not found with id: "
                            + request.getComponentPartId()));

    // Self-reference
    if (partId.equals(request.getComponentPartId())) {
        throw new IllegalArgumentException(
                "A part cannot be its own component");
    }

    // Duplicate
    if (bomItemRepository.existsByParentPartIdAndComponentPartId(
            partId,
            request.getComponentPartId())) {

        throw new IllegalArgumentException(
                "Component already exists in this BOM");
    }

    // Circular dependency
    if (createsCircularDependency(partId, request.getComponentPartId())) {
        throw new IllegalArgumentException(
                "Circular BOM dependency detected");
    }

    BomItem bomItem = new BomItem();

    bomItem.setParentPart(parentPart);
    bomItem.setComponentPart(componentPart);
    bomItem.setQuantity(request.getQuantity());

    return bomItemRepository.save(bomItem);
}

    
    private boolean createsCircularDependency(
        Long parentPartId,
        Long componentPartId) {

    return isReachable(componentPartId, parentPartId);
}

    private boolean isReachable(
        Long currentPartId,
        Long targetPartId) {

        if (currentPartId.equals(targetPartId)) {
        return true;
        }

         List<BomItem> children =
            bomItemRepository.findByParentPartId(currentPartId);

        for (BomItem item : children) {

            Long childId = item.getComponentPart().getId();

            if (isReachable(childId, targetPartId)) {
            return true;
            }
        }

        return false;
}


    public List<BomItemResponse> getBomItems(Long partId) {

    if (!partRepository.existsById(partId)) {
        throw new RuntimeException(
                "Part not found with id: " + partId);
    }

    return bomItemRepository.findByParentPartId(partId)
            .stream()
            .map(item -> {

                BomItemResponse response = new BomItemResponse();

                response.setBomItemId(item.getId());

                response.setComponentPartId(
                        item.getComponentPart().getId());

                response.setComponentPartNumber(
                        item.getComponentPart().getPartNumber());

                response.setComponentName(
                        item.getComponentPart().getName());

                response.setQuantity(item.getQuantity());

                return response;
            })
            .toList();
}

   public void deleteBomItem(Long partId, Long bomItemId) {

    if (!partRepository.existsById(partId)) {
        throw new RuntimeException(
                "Part not found with id: " + partId);
    }

    if (!bomItemRepository.existsByIdAndParentPartId(
            bomItemId,
            partId)) {

        throw new RuntimeException(
                "BOM item not found for this parent part");
    }

    bomItemRepository.deleteById(bomItemId);
}

    public BomItem updateBomQuantity(Long bomItemId, Integer quantity) {

    if (quantity == null || quantity < 1) {
        throw new IllegalArgumentException(
                "Quantity must be at least 1");
    }

    BomItem bomItem = bomItemRepository.findById(bomItemId)
            .orElseThrow(() -> new RuntimeException(
                    "BOM item not found with id: " + bomItemId));

    bomItem.setQuantity(quantity);

    return bomItemRepository.save(bomItem);
}

public BomTreeResponse getBomTree(Long partId) {

    Part part = partRepository.findById(partId)
            .orElseThrow(() -> new RuntimeException(
                    "Part not found with id: " + partId));

    return buildBomTree(part, 1);
}

private BomTreeResponse buildBomTree(Part part, Integer quantity) {

    BomTreeResponse response = new BomTreeResponse();

    response.setPartId(part.getId());
    response.setPartNumber(part.getPartNumber());
    response.setName(part.getName());
    response.setQuantity(quantity);

    List<BomItem> bomItems =
            bomItemRepository.findByParentPartId(part.getId());

    for (BomItem item : bomItems) {

        BomTreeResponse child =
                buildBomTree(
                        item.getComponentPart(),
                        item.getQuantity()
                );

        response.getChildren().add(child);
    }

    return response;
}


public List<WhereUsedResponse> getWhereUsed(Long partId) {

    // Check whether the requested part exists
    if (!partRepository.existsById(partId)) {
        throw new RuntimeException(
                "Part not found with id: " + partId);
    }

    // Stores all direct and indirect parents
    Map<Long, WhereUsedResponse> results = new LinkedHashMap<>();

    // Tracks the current traversal path to prevent cycles
    Set<Long> visited = new HashSet<>();

    findAllParents(partId, 1, results, visited);

    return new ArrayList<>(results.values());
}

private void findAllParents(
        Long componentPartId,
        int quantityMultiplier,
        Map<Long, WhereUsedResponse> results,
        Set<Long> visited) {

    // Prevent circular traversal
    if (!visited.add(componentPartId)) {
        return;
    }

    // Find direct parents of the current component
    List<BomItem> bomItems =
            bomItemRepository.findByComponentPartId(componentPartId);

    for (BomItem item : bomItems) {

        Part parent = item.getParentPart();

        // Calculate cumulative quantity
        int cumulativeQuantity =
                quantityMultiplier * item.getQuantity();

        // Check whether this parent is already in results
        WhereUsedResponse response =
                results.get(parent.getId());

        if (response == null) {

            response = new WhereUsedResponse();

            response.setPartId(parent.getId());
            response.setPartNumber(parent.getPartNumber());
            response.setName(parent.getName());
            response.setQuantity(cumulativeQuantity);

            results.put(parent.getId(), response);

        } else {

            // Accumulate quantity if multiple paths lead to this parent
            response.setQuantity(
                    response.getQuantity() + cumulativeQuantity);
        }

        // Recursively find parents of this parent
        findAllParents(
                parent.getId(),
                cumulativeQuantity,
                results,
                visited
        );
    }

    // Allow this part to be visited through another path
    visited.remove(componentPartId);
}



}