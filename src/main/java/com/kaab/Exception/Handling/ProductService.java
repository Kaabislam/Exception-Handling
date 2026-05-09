package com.kaab.Exception.Handling;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void createProduct(Product product) {
        Optional<Product> products = productRepository.findByName(product.getName());
        if(products.isPresent()){
          throw new DuplicateProductException("Product name already Present " +product.getName());
        }
        productRepository.save(product);
    }
}
