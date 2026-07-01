package com.Module_27.service;

import com.Module_27.dto.ProductResponse;
import com.Module_27.dto.StockRequest;
import com.Module_27.entity.Inventory;
import com.Module_27.entity.Product;
import com.Module_27.exception.InsufficientStockException;
import com.Module_27.exception.ResourceNotFoundException;
import com.Module_27.repository.InventoryRepository;
import com.Module_27.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryRepository historyRepository;

    public InventoryService(ProductRepository productRepository,
                            InventoryRepository historyRepository) {
        this.productRepository = productRepository;
        this.historyRepository = historyRepository;
    }

    @Transactional
    public ProductResponse stockIn(Long productId, StockRequest request) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        product.setQuantity(product.getQuantity() + request.getQuantity());

        productRepository.save(product);

        saveHistory(product,
                request.getQuantity(),
                "STOCK_IN");

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    @Transactional
    public ProductResponse stockOut(Long productId, StockRequest request) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - request.getQuantity());

        productRepository.save(product);

        saveHistory(product,
                request.getQuantity(),
                "STOCK_OUT");

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public Integer getCurrentStock(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        return product.getQuantity();
    }

    public List<Inventory> getInventoryHistory(Long productId) {

        productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        return historyRepository.findByProductId(productId);
    }

    private void saveHistory(Product product,
                             Integer quantity,
                             String operation) {

        Inventory history = new Inventory();

        history.setProduct(product);
        history.setOperation(operation);
        history.setQuantity(quantity);
        history.setCreatedAt(LocalDateTime.now());

        historyRepository.save(history);
    }
}