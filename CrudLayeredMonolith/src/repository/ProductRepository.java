package repository;

import model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    void save(Product product);
    void update(Product product);
    void delete(int id);
    List<Product> findAll();
    Optional<Product> findById(int id);
}
