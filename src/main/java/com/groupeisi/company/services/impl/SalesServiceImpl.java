package com.groupeisi.company.services.impl;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.ProductEntity;
import com.groupeisi.company.entities.SalesEntity;
import com.groupeisi.company.mappers.SalesMapper;
import com.groupeisi.company.repository.ProductRepository;
import com.groupeisi.company.repository.SalesRepository;
import com.groupeisi.company.services.ISalesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class SalesServiceImpl implements ISalesService {
    private SalesRepository salesRepository = new SalesRepository();
    private ProductRepository productRepository = new ProductRepository();
    private SalesMapper salesMapper = new SalesMapper();
    private static Logger logger = LoggerFactory.getLogger(HibernateUtil.class);

    @Override
    public SalesDto create(SalesDto salesDto) {
        try {
            ProductEntity product = productRepository.find(salesDto.getProductRef());
            if (product == null) {
                logger.error("Product not found: {}", salesDto.getProductRef());
                return null;
            }

            if (product.getStock() < salesDto.getQuantity()) {
                logger.error("Insufficient stock for product: {}", salesDto.getProductRef());
                return null;
            }

            SalesEntity entity = salesMapper.toSalesEntity(salesDto);
            entity.setProduct(product);

            // Update product stock (subtract)
            product.setStock(product.getStock() - salesDto.getQuantity());
            productRepository.update(product);

            boolean result = salesRepository.create(entity);
            if (result) {
                logger.info("Sale created for product: {}", salesDto.getProductRef());
                return salesMapper.toSalesDto(entity);
            }
        } catch (Exception e) {
            logger.error("Error creating sale: ", e);
        }
        return null;
    }

    @Override
    public SalesDto update(SalesDto salesDto) {
        try {
            SalesEntity entity = salesMapper.toSalesEntity(salesDto);
            boolean result = salesRepository.update(entity);
            if (result) {
                logger.info("Sale updated: {}", salesDto.getId());
                return salesDto;
            }
        } catch (Exception e) {
            logger.error("Error updating sale: ", e);
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        try {
            boolean result = salesRepository.delete(String.valueOf(id));
            if (result) {
                logger.info("Sale deleted: {}", id);
            }
            return result;
        } catch (Exception e) {
            logger.error("Error deleting sale: ", e);
            return false;
        }
    }

    @Override
    public SalesDto find(Long id) {
        try {
            SalesEntity entity = salesRepository.find(String.valueOf(id));
            return salesMapper.toSalesDto(entity);
        } catch (Exception e) {
            logger.error("Error finding sale: ", e);
            return null;
        }
    }

    @Override
    public List<SalesDto> all() {
        try {
            List<SalesEntity> entities = salesRepository.all();
            return salesMapper.toListSalesDto(entities);
        } catch (Exception e) {
            logger.error("Error getting all sales: ", e);
            return null;
        }
    }
}