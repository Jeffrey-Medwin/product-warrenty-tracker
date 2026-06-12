package com.product.warrentytracker.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import com.product.warrentytracker.entity.ProductEntity;
import com.product.warrentytracker.service.ProductService;


@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductEntity>> getAllProductes() {
        try {
            List<ProductEntity> allProducts = productService.getAllProductes();
            return new ResponseEntity<>(allProducts, HttpStatus.OK);
        } catch (Exception e) {
            // TODO: handle exception
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    

}
