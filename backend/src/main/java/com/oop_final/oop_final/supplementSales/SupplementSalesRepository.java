package com.oop_final.oop_final.supplementSales;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SupplementSalesRepository extends JpaRepository<SupplementSales, SupplementSalesId> {

    List<SupplementSales> findByBuyerIdAndBuyerType(Long buyerId, String buyerType);

    List<SupplementSales> findBySupplementId(Long supplementId);

    List<SupplementSales> findByBuyerType(String buyerType);
}