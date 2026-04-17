package com.groupeisi.company.mappers;

import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.SalesEntity;

import java.util.ArrayList;
import java.util.List;

public class SalesMapper {
    public SalesDto toSalesDto(SalesEntity entity) {
        if (entity == null) return null;
        SalesDto dto = new SalesDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
            dto.setProductName(entity.getProduct().getName());
        }
        return dto;
    }

    public SalesEntity toSalesEntity(SalesDto dto) {
        if (dto == null) return null;
        SalesEntity entity = new SalesEntity();
        entity.setId(dto.getId());
        entity.setDateP(dto.getDateP());
        entity.setQuantity(dto.getQuantity());
        return entity;
    }

    public List<SalesDto> toListSalesDto(List<SalesEntity> entities) {
        if (entities == null) return null;
        List<SalesDto> dtos = new ArrayList<>();
        for (SalesEntity e : entities) {
            dtos.add(toSalesDto(e));
        }
        return dtos;
    }
}