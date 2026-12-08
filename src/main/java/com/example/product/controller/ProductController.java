package com.example.product.controller;


import com.example.product.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class ProductController {

    ArrayList<Product>  products=new ArrayList<>();

    @GetMapping("/")
    ArrayList<Product> getName()
    {
        return products;
    }

    @PutMapping("/{id}")
    ArrayList<Product> updateData(
            @PathVariable int id,
            @RequestBody Product newProduct) {

        for (Product product : products) {

            if (product.getId() == id) {

                product.setName(newProduct.getName());
                product.setAddress(newProduct.getAddress());

                break;
            }  
        }

        return products;
    }


    @PostMapping("/")
    ArrayList<Product>  addname(@RequestBody Product product)
    {
        products.add(product);
        return products;
    }

    @DeleteMapping("/{id}")
    ArrayList<Product> deleteData(@PathVariable int id)
    {
        products.removeIf(product -> product.getId() == id);
        return products;
    }


//    @DeleteMapping("/id")
//     ArrayList<Product> del(@PathVariable int id)
//    {
//        products.removeIf(product -> product.getId()==id);
//        return products;
//    }






}
