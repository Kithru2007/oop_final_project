package com.oop_final.oop_final.supplementSales;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "supplement_sales")

@IdClass(SupplementSalesId.class)
public class SupplementSales {

    @Id
    private Long buyerId;

    @Id
    private Long supplementId;

    @Id
    private String buyerType;

    @Column(nullable = false)
    private int quantity;

    @Column(updatable = false)
    private LocalDateTime purchasedAt;

    @PrePersist
    public void beforeCreate() {
        this.purchasedAt = LocalDateTime.now();
    }


    public Long getBuyerId() { return buyerId; }
    public void setBuyerId(Long buyerId) { this.buyerId = buyerId; }

    public Long getSupplementId() { return supplementId; }
    public void setSupplementId(Long supplementId) { this.supplementId = supplementId; }

    public String getBuyerType() { return buyerType; }
    public void setBuyerType(String buyerType) { this.buyerType = buyerType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LocalDateTime getPurchasedAt() { return purchasedAt; }
}