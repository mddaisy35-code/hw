package com.daisy.hw.Controller;
import java.util.List;

import com.daisy.hw.Entity.ProductEntity;
import com.daisy.hw.Service.ProductService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/insert")
    public String insertProduct(@RequestBody ProductEntity p) {
        return service.insertProduct(p);
    }

    @GetMapping("/view/{id}")
    public ProductEntity viewProduct(@PathVariable int id) {
        return service.viewProduct(id);
    }

    @GetMapping("/view")
    public List<ProductEntity> viewAllProducts() {
        return service.viewAllProducts();
    }

    @PutMapping("/update")
    public String updateProduct(@RequestBody ProductEntity p) {
        return service.updateProduct(p);
    }

}