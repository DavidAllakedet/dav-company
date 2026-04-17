package com.groupeisi.company.mappers;

import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.PurchasesEntity;

import java.util.ArrayList;
import java.util.List;

public class PurchasesMapper {
    public PurchasesDto toPurchasesDto(PurchasesEntity entity) {
        if (entity == null) return null;
        PurchasesDto dto = new PurchasesDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
            dto.setProductName(entity.getProduct().getName());
        }
        return dto;
    }

    public PurchasesEntity toPurchasesEntity(PurchasesDto dto) {
        if (dto == null) return null;
        PurchasesEntity entity = new PurchasesEntity();
        entity.setId(dto.getId());
        entity.setDateP(dto.getDateP());
        entity.setQuantity(dto.getQuantity());
        return entity;
    }

    public List<PurchasesDto> toListPurchasesDto(List<PurchasesEntity> entities) {
        if (entities == null) return null;
        List<PurchasesDto> dtos = new ArrayList<>();
        for (PurchasesEntity e : entities) {
            dtos.add(toPurchasesDto(e));
        }
        return dtos;
    }
}