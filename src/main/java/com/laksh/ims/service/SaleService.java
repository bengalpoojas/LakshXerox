
package com.laksh.ims.service;

import com.laksh.ims.entity.Product;
import com.laksh.ims.entity.Sale;
import com.laksh.ims.repository.ProductRepository;
import com.laksh.ims.repository.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;

    public SaleService(
            SaleRepository saleRepository,
            ProductRepository productRepository) {

        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Sale saveSale(Sale sale) {

        sale.getItems().forEach(item -> {

            Product product =
                    productRepository.findById(
                                    Long.valueOf(item.getProductCode()))
                            .orElseThrow();

            product.setQuantity(
                    product.getQuantity() - item.getQuantity());

            productRepository.save(product);

            item.setSale(sale);
        });

        return saleRepository.save(sale);
    }

    public long count() {
        return saleRepository.count();
    }

    public Double getTotalSalesAmount() {

        return saleRepository.findAll()
                .stream()
                .mapToDouble(Sale::getTotalAmount)
                .sum();
    }
}

