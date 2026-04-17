package com.groupeisi.company.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "product")
public class ProductEntity implements Serializable {
    @Id
    @Column(length = 50)
    private String ref;

    @Column(length = 200, nullable = false)
    private String name;

    @Column(nullable = false)
    private double stock;

    public ProductEntity() {
    }

    public ProductEntity(String ref, String name, double stock) {
        this.ref = ref;
        this.name = name;
        this.stock = stock;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }
}