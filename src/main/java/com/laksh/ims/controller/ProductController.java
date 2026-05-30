
package com.laksh.ims.controller;

import com.laksh.ims.entity.Product;
import com.laksh.ims.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {

        model.addAttribute(
                "products",
                service.findAll());

        return "products";
    }

    @GetMapping("/new")
    public String addForm(Model model) {

        model.addAttribute(
                "product",
                new Product());

        return "product-form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute Product product,
            BindingResult result) {

        if (result.hasErrors()) {
            return "product-form";
        }

        service.save(product);

        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(
            @PathVariable Long id,
            Model model) {

        Product product = service.findById(id);

        if (product == null) {
            return "redirect:/products";
        }

        model.addAttribute(
                "product",
                product);

        return "product-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id) {

        service.delete(id);

        return "redirect:/products";
    }
}

