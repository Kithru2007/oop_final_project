package com.oop_final.oop_final.supplementSales;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplementSalesService {

    @Autowired
    private SupplementSalesRepository supplementSalesRepository;

    public SupplementSales buySupplement(SupplementSales sale) {
        if (!sale.getBuyerType().equals("MEMBER") && !sale.getBuyerType().equals("TRAINER")) {
            throw new RuntimeException("buyerType must be either MEMBER or TRAINER");
        }

        if (sale.getQuantity() <= 0) {
            throw new RuntimeException("Quantity must be greater than 0");
        }

        return supplementSalesRepository.save(sale);
    }

    public List<SupplementSales> getPurchasesByBuyer(Long buyerId, String buyerType) {
        return supplementSalesRepository.findByBuyerIdAndBuyerType(buyerId, buyerType);
    }

    public List<SupplementSales> getPurchasesBySupplement(Long supplementId) {
        return supplementSalesRepository.findBySupplementId(supplementId);
    }

    public List<SupplementSales> getAllSales() {
        return supplementSalesRepository.findAll();
    }
}