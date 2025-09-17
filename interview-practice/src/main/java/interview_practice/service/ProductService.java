package interview_practice.service;

import interview_practice.model.Product;
import interview_practice.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> findByPriceLessThan(double maxPrice) {
        return repo.findByPriceLessThan(maxPrice);
    }
}
