package com.oop_final.oop_final.supplementSales;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/supplement-sales")
@CrossOrigin(origins = "*")
public class SupplementSalesController {

    @Autowired
    private SupplementSalesService supplementSalesService;

    @PostMapping
    public ResponseEntity<SupplementSales> buySupplement(@RequestBody SupplementSales sale) {
        SupplementSales saved = supplementSalesService.buySupplement(sale);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/buyer/{buyerId}")
    public List<SupplementSales> getPurchasesByBuyer(
            @PathVariable Long buyerId,
            @RequestParam String buyerType) { // ?buyerType=MEMBER
        return supplementSalesService.getPurchasesByBuyer(buyerId, buyerType);
    }

    @GetMapping("/supplement/{supplementId}")
    public List<SupplementSales> getPurchasesBySupplement(@PathVariable Long supplementId) {
        return supplementSalesService.getPurchasesBySupplement(supplementId);
    }

    @GetMapping
    public List<SupplementSales> getAllSales() {
        return supplementSalesService.getAllSales();
    }
}