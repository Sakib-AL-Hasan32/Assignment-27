package com.Module_27.controller;

import com.Module_27.dto.ProductResponse;
import com.Module_27.dto.StockRequest;
import com.Module_27.entity.Inventory;
import com.Module_27.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/{productId}/stock-in")
    public ProductResponse stockIn(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request) {

        return inventoryService.stockIn(productId, request);
    }

    // Stock Out
    @PostMapping("/{productId}/stock-out")
    public ProductResponse stockOut(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request) {

        return inventoryService.stockOut(productId, request);
    }

    // Get Current Stock
    @GetMapping("/{productId}/stock")
    public Integer getCurrentStock(
            @PathVariable Long productId) {

        return inventoryService.getCurrentStock(productId);
    }

    // Get Inventory History
    @GetMapping("/{productId}/history")
    public List<Inventory> getInventoryHistory(
            @PathVariable Long productId) {

        return inventoryService.getInventoryHistory(productId);
    }
}