
package com.laksh.ims.service;

import com.laksh.ims.entity.Product;
import com.laksh.ims.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public Product findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Product> getLowStockProducts() {
        return repository.findByQuantityLessThan(10);
    }

    public long getTotalProducts() {
        return repository.count();
    }

    public boolean productExists(Long id) {
        return repository.existsById(id);
    }

    public long getLowStockCount() {
        return repository.findByQuantityLessThan(10).size();
    }

    public double getTotalInventoryValue() {

        return repository.findAll()
                .stream()
                .mapToDouble(p ->
                        p.getQuantity() * p.getPurchasePrice())
                .sum();
    }

    public List<Product> getInventoryReport() {
        return repository.findAll();
    }
}

