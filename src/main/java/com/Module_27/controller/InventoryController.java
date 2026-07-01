package com.Module_27.controller;

import com.Module_27.dto.StockRequest;
import com.Module_27.entity.Inventory;
import com.Module_27.entity.Product;
import com.Module_27.service.InventoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/{productId}/stock-in")
    public Product stockIn(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request) {

        return inventoryService.stockIn(productId, request);
    }

    @PostMapping("/{productId}/stock-out")
    public Product stockOut(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request) {

        return inventoryService.stockOut(productId, request);
    }

    @GetMapping("/{productId}/stock")
    public Integer getCurrentStock(
            @PathVariable Long productId) {

        return inventoryService.getCurrentStock(productId);
    }

    @GetMapping("/{productId}/history")
    public List<Inventory> getInventoryHistory(
            @PathVariable Long productId) {

        return inventoryService.getInventoryHistory(productId);
    }
}
