package com.example.demo.controller;

import com.example.demo.dto.ProductRequestDTO;
import com.example.demo.dto.ProductResponseDTO;
import com.example.demo.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @RequestMapping("/all")
    public List<ProductResponseDTO> getAllProducts(){
        return productService.getAllProducts();
    }
    @PostMapping("/create")
    public void createProduct(@RequestBody ProductRequestDTO request){
        productService.createProduct(request);
    }

    @GetMapping("{id}")
    public ProductResponseDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PutMapping("{id}")
    public void updateProduct(@PathVariable Long id, @RequestBody ProductRequestDTO request){
        productService.updateProduct(id, request);
    }

    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }



}
