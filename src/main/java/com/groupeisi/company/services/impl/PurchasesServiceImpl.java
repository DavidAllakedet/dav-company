package com.groupeisi.company.services.impl;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.ProductEntity;
import com.groupeisi.company.entities.PurchasesEntity;
import com.groupeisi.company.mappers.PurchasesMapper;
import com.groupeisi.company.repository.PurchasesRepository;
import com.groupeisi.company.repository.ProductRepository;
import com.groupeisi.company.services.IPurchasesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class PurchasesServiceImpl implements IPurchasesService {
    private PurchasesRepository purchasesRepository = new PurchasesRepository();
    private ProductRepository productRepository = new ProductRepository();
    private PurchasesMapper purchasesMapper = new PurchasesMapper();
    private static Logger logger = LoggerFactory.getLogger(HibernateUtil.class);

    @Override
    public PurchasesDto create(PurchasesDto purchasesDto) {
        try {
            ProductEntity product = productRepository.find(purchasesDto.getProductRef());
            if (product == null) {
                logger.error("Product not found: {}", purchasesDto.getProductRef());
                return null;
            }

            PurchasesEntity entity = purchasesMapper.toPurchasesEntity(purchasesDto);
            entity.setProduct(product);

            // Update product stock (add)
            product.setStock(product.getStock() + purchasesDto.getQuantity());
            productRepository.update(product);

            boolean result = purchasesRepository.create(entity);
            if (result) {
                logger.info("Purchase created for product: {}", purchasesDto.getProductRef());
                return purchasesMapper.toPurchasesDto(entity);
            }
        } catch (Exception e) {
            logger.error("Error creating purchase: ", e);
        }
        return null;
    }

    @Override
    public PurchasesDto update(PurchasesDto purchasesDto) {
        try {
            PurchasesEntity entity = purchasesMapper.toPurchasesEntity(purchasesDto);
            boolean result = purchasesRepository.update(entity);
            if (result) {
                logger.info("Purchase updated: {}", purchasesDto.getId());
                return purchasesDto;
            }
        } catch (Exception e) {
            logger.error("Error updating purchase: ", e);
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        try {
            boolean result = purchasesRepository.delete(String.valueOf(id));
            if (result) {
                logger.info("Purchase deleted: {}", id);
            }
            return result;
        } catch (Exception e) {
            logger.error("Error deleting purchase: ", e);
            return false;
        }
    }

    @Override
    public PurchasesDto find(Long id) {
        try {
            PurchasesEntity entity = purchasesRepository.find(String.valueOf(id));
            return purchasesMapper.toPurchasesDto(entity);
        } catch (Exception e) {
            logger.error("Error finding purchase: ", e);
            return null;
        }
    }

    @Override
    public List<PurchasesDto> all() {
        try {
            List<PurchasesEntity> entities = purchasesRepository.all();
            return purchasesMapper.toListPurchasesDto(entities);
        } catch (Exception e) {
            logger.error("Error getting all purchases: ", e);
            return null;
        }
    }
}