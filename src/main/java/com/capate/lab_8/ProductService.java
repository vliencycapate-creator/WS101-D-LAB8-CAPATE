package com.capate.lab_8;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
public class ProductService {
    private static final List<Product> products = new ArrayList<>();
    private static int productCount = 0;
    static {
        products.add(new Product(++productCount, "paper", 20.00F));
        products.add(new Product(++productCount, "pencil", 11.50F));
        products.add(new Product(++productCount, "eraser", 25.99F));
    }

    public List<Product> getProducts() { return products; }

    public Product getProductById(int id) {
        Predicate<? super Product> predicate = product -> product.id() == id;
        return products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Resources not found"));
    }

    public Product addProduct(String name, float price){
        return addProduct(++productCount, name, price);
    }

    public Product addProduct(int id, String name, float price) {
        Product product = new Product(id, name, price);
        products.add(product);
        return product;
    }

    public String deleteProductById(int id) {
        Predicate<? super Product> predicate = product -> product.id() == id;
        products.remove(products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Resource not found")));
        return "Product deleted successful";
    }

    public Product updateProductById(int id, String name, float price) {
        Predicate<? super Product> predicate = product -> product.id() == id;
        Product product = products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Resource not found"));
        String productName = !name.isEmpty() ? name : product.name();
        float productPrice = price <= 0? product.price() : price;
        Product updatedProduct = new Product(id, productName, productPrice);
        this.deleteProductById(product.id());
        this.addProduct(updatedProduct.id(), updatedProduct.name(), updatedProduct.price());
        return updatedProduct;
    }
}
