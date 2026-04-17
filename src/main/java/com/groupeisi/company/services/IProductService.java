package com.groupeisi.company.services;

import com.groupeisi.company.dto.ProductDto;
import java.util.List;

public interface IProductService {
    ProductDto create(ProductDto productDto);
    ProductDto update(ProductDto productDto);
    boolean delete(String ref);
    ProductDto find(String ref);
    List<ProductDto> all();
}