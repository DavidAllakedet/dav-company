package com.groupeisi.company.services;

import com.groupeisi.company.dto.PurchasesDto;
import java.util.List;

public interface IPurchasesService {
    PurchasesDto create(PurchasesDto purchasesDto);
    PurchasesDto update(PurchasesDto purchasesDto);
    boolean delete(Long id);
    PurchasesDto find(Long id);
    List<PurchasesDto> all();
}