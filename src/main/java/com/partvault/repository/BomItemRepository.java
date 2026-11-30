package com.partvault.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.partvault.entity.BomItem;

public interface BomItemRepository extends JpaRepository<BomItem, Long> {

    List<BomItem> findByParentPartId(Long parentPartId);

    List<BomItem> findByComponentPartId(Long componentPartId);

    boolean existsByParentPartIdAndComponentPartId(
            Long parentPartId,
            Long componentPartId
    );

    boolean existsByIdAndParentPartId(
            Long id,
            Long parentPartId
    );
}
