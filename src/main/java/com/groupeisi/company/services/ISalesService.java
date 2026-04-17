package com.groupeisi.company.services;

import com.groupeisi.company.dto.SalesDto;
import java.util.List;

public interface ISalesService {
    SalesDto create(SalesDto salesDto);
    SalesDto update(SalesDto salesDto);
    boolean delete(Long id);
    SalesDto find(Long id);
    List<SalesDto> all();
}