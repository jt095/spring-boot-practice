package interview_practice.repositories;

import interview_practice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // TODO: Add method to find products cheaper than given price
    List<Product> findByPriceLessThan(double price);
}