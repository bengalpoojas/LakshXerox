package com.laksh.ims.controller;

import com.laksh.ims.service.ProductService;
import com.laksh.ims.repository.SaleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final ProductService productService;
    private final SaleRepository saleRepository;

    public ReportController(
            ProductService productService,
            SaleRepository saleRepository) {

        this.productService = productService;
        this.saleRepository = saleRepository;
    }

    @GetMapping("/reports/sales")
    public String salesReport(Model model) {

        model.addAttribute(
                "sales",
                saleRepository.findAll());

        return "reports/sales-report";
    }

    @GetMapping("/reports/inventory")
    public String inventoryReport(Model model) {

        model.addAttribute(
                "products",
                productService.findAll());

        return "reports/inventory-report";
    }

    @GetMapping("/reports/low-stock")
    public String lowStockReport(Model model) {

        model.addAttribute(
                "products",
                productService.getLowStockProducts());

        return "reports/low-stock-report";
    }
}