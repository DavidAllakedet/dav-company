package com.groupeisi.company.services.impl;

import com.groupeisi.company.config.HibernateUtil;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.ProductEntity;
import com.groupeisi.company.mappers.ProductMapper;
import com.groupeisi.company.repository.ProductRepository;
import com.groupeisi.company.services.IProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class ProductServiceImpl implements IProductService {
    private ProductRepository productRepository = new ProductRepository();
    private ProductMapper productMapper = new ProductMapper();
    private static Logger logger = LoggerFactory.getLogger(HibernateUtil.class);

    @Override
    public ProductDto create(ProductDto productDto) {
        try {
            boolean result = productRepository.create(productMapper.toProductEntity(productDto));
            if (result) {
                logger.info("Product created: {}", productDto.getRef());
                return productDto;
            }
        } catch (Exception e) {
            logger.error("Error creating product: ", e);
        }
        return null;
    }

    @Override
    public ProductDto update(ProductDto productDto) {
        try {
            boolean result = productRepository.update(productMapper.toProductEntity(productDto));
            if (result) {
                logger.info("Product updated: {}", productDto.getRef());
                return productDto;
            }
        } catch (Exception e) {
            logger.error("Error updating product: ", e);
        }
        return null;
    }

    @Override
    public boolean delete(String ref) {
        try {
            boolean result = productRepository.delete(ref);
            if (result) {
                logger.info("Product deleted: {}", ref);
            }
            return result;
        } catch (Exception e) {
            logger.error("Error deleting product: ", e);
            return false;
        }
    }

    @Override
    public ProductDto find(String ref) {
        try {
            ProductEntity entity = productRepository.find(ref);
            if (entity != null) {
                return productMapper.toProductDto(entity);
            }
        } catch (Exception e) {
            logger.error("Error finding product: ", e);
        }
        return null;
    }

    @Override
    public List<ProductDto> all() {
        try {
            List<ProductEntity> entities = productRepository.all();
            return productMapper.toListProductDto(entities);
        } catch (Exception e) {
            logger.error("Error getting all products: ", e);
            return null;
        }
    }
}