package com.oop_final.oop_final.supplementSales;

import java.io.Serializable;
import java.util.Objects;

public class SupplementSalesId implements Serializable {

    private Long buyerId;
    private Long supplementId;

    private String buyerType;

    public SupplementSalesId() {}

    public SupplementSalesId(Long buyerId, Long supplementId, String buyerType) {
        this.buyerId = buyerId;
        this.supplementId = supplementId;
        this.buyerType = buyerType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SupplementSalesId)) return false;
        SupplementSalesId that = (SupplementSalesId) o;
        return Objects.equals(buyerId, that.buyerId) &&
                Objects.equals(supplementId, that.supplementId) &&
                Objects.equals(buyerType, that.buyerType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buyerId, supplementId, buyerType);
    }

    public Long getBuyerId() { return buyerId; }
    public void setBuyerId(Long buyerId) { this.buyerId = buyerId; }

    public Long getSupplementId() { return supplementId; }
    public void setSupplementId(Long supplementId) { this.supplementId = supplementId; }

    public String getBuyerType() { return buyerType; }
    public void setBuyerType(String buyerType) { this.buyerType = buyerType; }
}