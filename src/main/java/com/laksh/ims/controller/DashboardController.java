package com.laksh.ims.controller;

import com.laksh.ims.service.CustomerService;
import com.laksh.ims.service.ProductService;
import com.laksh.ims.service.SaleService;
import com.laksh.ims.service.SupplierService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ProductService productService;
    private final CustomerService customerService;
    private final SupplierService supplierService;
    private final SaleService saleService;

    public DashboardController(
            ProductService productService,
            CustomerService customerService,
            SupplierService supplierService,
            SaleService saleService) {

        this.productService = productService;
        this.customerService = customerService;
        this.supplierService = supplierService;
        this.saleService = saleService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalProducts",
                productService.getTotalProducts());

        model.addAttribute("totalCustomers",
                customerService.count());

        model.addAttribute("totalSuppliers",
                supplierService.count());

        model.addAttribute("totalSales",
                saleService.count());

        model.addAttribute("totalSalesAmount",
                saleService.getTotalSalesAmount());

        model.addAttribute("lowStockProducts",
                productService.getLowStockProducts());

        return "dashboard";
    }
}