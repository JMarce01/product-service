package com.justinmarcelino.product.controller;

import com.justinmarcelino.product.dto.ProductRequest;
import com.justinmarcelino.product.dto.ProductResponse;
import com.justinmarcelino.product.model.Product;
import com.justinmarcelino.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProducts(@RequestBody ProductRequest productRequest){
        return productService.createProduct(productRequest);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts(){
        return productService.getAllProducts();
    }
//    @GetMapping("/id")
//    @ResponseStatus(HttpStatus.OK)
//    public void getProduct(){
//    }

}
