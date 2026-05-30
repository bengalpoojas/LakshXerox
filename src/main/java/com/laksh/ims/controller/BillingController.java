
package com.laksh.ims.controller;

import com.laksh.ims.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BillingController {

    private final ProductRepository productRepository;

    public BillingController(
            ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    @GetMapping("/billing")
    public String billing(Model model) {

        model.addAttribute(
                "products",
                productRepository.findAll());

        return "billing";
    }
}

