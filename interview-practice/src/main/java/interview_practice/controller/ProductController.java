package interview_practice.controller;

import interview_practice.model.Product;
import interview_practice.repositories.ProductRepository;
import interview_practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/byPrice")
    public ResponseEntity<List<Product>> findByPriceLessThan(@RequestParam double maxPrice) {
        List<Product> products = service.findByPriceLessThan(maxPrice);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }
}
