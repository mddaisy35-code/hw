package com.daisy.hw.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.daisy.hw.Entity.ProductEntity;

@Repository
public interface ProductRepos extends JpaRepository<ProductEntity, Integer> {

}