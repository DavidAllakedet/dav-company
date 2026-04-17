package com.groupeisi.company.dto;

import java.io.Serializable;
import java.util.Date;

public class PurchasesDto implements Serializable {
    private Long id;
    private Date dateP;
    private double quantity;
    private String productRef;
    private String productName;

    public PurchasesDto() {
    }

    public PurchasesDto(Long id, Date dateP, double quantity, String productRef, String productName) {
        this.id = id;
        this.dateP = dateP;
        this.quantity = quantity;
        this.productRef = productRef;
        this.productName = productName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateP() {
        return dateP;
    }

    public void setDateP(Date dateP) {
        this.dateP = dateP;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public String getProductRef() {
        return productRef;
    }

    public void setProductRef(String productRef) {
        this.productRef = productRef;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}