package net.onlineshopping.springboot.service;

import net.onlineshopping.springboot.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    // Constructor to add some sample products
    public ProductService() {
        products.add(new Product(1L, "Laptop", 75000.0));
        products.add(new Product(2L, "Smartphone", 25000.0));
    }

    // Method used in ProductController
    public List<Product> getAllProducts() {
        return products;
    }

    public Optional<Product> getProductById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Product createProduct(Product product) {
        products.add(product);
        return product;
    }

    // Method to add a product (used by POST mapping)
    public Product addProduct(Product product) {
        products.add(product);
        return product;
    }
    public Optional<Product> updateProduct(Long id, Product updatedProduct) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(existingProduct -> {
                    existingProduct.setName(updatedProduct.getName());
                    existingProduct.setPrice(updatedProduct.getPrice());
                    return existingProduct;
                });
    }
    public boolean deleteProduct(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }


}
