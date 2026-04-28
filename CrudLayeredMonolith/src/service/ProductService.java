package service;

import model.Product;
import repository.ProductRepository;
import java.util.List;

public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void registerProduct(String name, String priceStr, String stockStr, String category) {
        if (name.isEmpty() || priceStr.isEmpty() || stockStr.isEmpty() || category.isEmpty()) {
            throw new IllegalArgumentException("All fields are required");
        }

        double price = Double.parseDouble(priceStr);
        int stock = Integer.parseInt(stockStr);

        if (price < 0 || stock < 0) {
            throw new IllegalArgumentException("Price and Stock must be greater than or equal to 0");
        }

        Product newProduct = new Product(0, name, price, stock, category);
        repository.save(newProduct);
    }

    public void updateProduct(int id, String name, String priceStr, String stockStr, String category) {
        double price = Double.parseDouble(priceStr);
        int stock = Integer.parseInt(stockStr);
        
        Product updatedProduct = new Product(id, name, price, stock, category);
        repository.update(updatedProduct);
    }

    public void deleteProduct(int id) {
        repository.delete(id);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }
}
