package com.daisy.hw.Service;

import com.daisy.hw.Repository.ProductRepos;

@org.springframework.stereotype.Service
public class ProductService {

    final com.daisy.hw.Repository.ProductRepos repo;

    ProductService(ProductRepos repo) {
        this.repo = repo;
    }

    // Insert Product
    public String insertProduct(com.daisy.hw.Entity.ProductEntity p) {
        repo.save(p);
        return "Product Saved Successfully";
    }

    // View Product By ID
    public com.daisy.hw.Entity.ProductEntity viewProduct(int id) {
        return repo.findById(id).orElse(null);
    }

    // View All Products
    public java.util.List<com.daisy.hw.Entity.ProductEntity> viewAllProducts() {
        return repo.findAll();
    }

    // Update Product
    public String updateProduct(com.daisy.hw.Entity.ProductEntity p) {
        repo.save(p);
        return "Product Updated Successfully";
    }

}