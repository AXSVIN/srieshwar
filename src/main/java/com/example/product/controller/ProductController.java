package com.example.product.controller;


import com.example.product.model.Product;
import com.example.product.respository.ProductRepo;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
//@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

     ProductRepo repository;

    public ProductController(ProductRepo repository) {
        this.repository = repository;
    }










    @GetMapping("/get")
    public List<Product> getName() {
        return repository.findAll();
    }








    
    @PutMapping("/put/{id}")
    public Product updateData(
            @PathVariable int id,
            @RequestBody Product newProduct) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(newProduct.getName());
        product.setAddress(newProduct.getAddress());

        return repository.save(product);
    }








    @PostMapping("/post")
    public Product addname(@RequestBody Product product) {
        product.setId(null);
        return repository.save(product);
    }















    @DeleteMapping("/delete/{id}")
    public String deleteData(@PathVariable int id) {
        repository.deleteById(id);++

        return "Product deleted successfully";
    }

}
