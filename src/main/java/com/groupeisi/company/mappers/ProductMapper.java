package com.groupeisi.company.mappers;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.ProductEntity;

import java.util.ArrayList;
import java.util.List;

public class ProductMapper {
    public ProductDto toProductDto(ProductEntity entity) {
        if (entity == null) return null;
        ProductDto dto = new ProductDto();
        dto.setRef(entity.getRef());
        dto.setName(entity.getName());
        dto.setStock(entity.getStock());
        return dto;
    }

    public ProductEntity toProductEntity(ProductDto dto) {
        if (dto == null) return null;
        return new ProductEntity(dto.getRef(), dto.getName(), dto.getStock());
    }

    public List<ProductDto> toListProductDto(List<ProductEntity> entities) {
        if (entities == null) return null;
        List<ProductDto> dtos = new ArrayList<>();
        for (ProductEntity e : entities) {
            dtos.add(toProductDto(e));
        }
        return dtos;
    }
}