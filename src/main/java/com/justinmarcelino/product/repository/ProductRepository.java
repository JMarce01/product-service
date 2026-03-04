package com.justinmarcelino.product.repository;

import com.justinmarcelino.product.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
