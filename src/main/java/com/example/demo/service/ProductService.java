package com.example.demo.service;

import com.example.demo.dto.ProductRequestDTO;
import com.example.demo.dto.ProductResponseDTO;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream().map(u ->new ProductResponseDTO(u.getId(), u.getName(), u.getPrice(), u.getQuantity())).toList();
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product =  productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found"));
        return new ProductResponseDTO(product.getId(), product.getName(), product.getPrice(), product.getQuantity());
    }

    public void createProduct(ProductRequestDTO request) {
        Product product = new Product(null, request.getName(), request.getPrice(), request.getQuantity(), LocalDateTime.now());
        productRepository.save(product);
    }

    public void updateProduct(Long id, ProductRequestDTO request) {
        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found"));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

}
