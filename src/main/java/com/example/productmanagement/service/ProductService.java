package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    Product saveProduct(Product product);

    void deleteProduct(Long id);

    List<Product> searchProducts(String keyword);

    List<Product> getProductsByCategory(String category);

    List<Product> searchAdvanced(String name, String category, BigDecimal minPrice, BigDecimal maxPrice, Sort sort);

    List<String> getAllCategories();

    Page<Product> searchProductsPaginated(String keyword, Pageable pageable);

    List<Product> getAllProducts(Sort sort);

    long getTotalProductCount();

    Map<String, Long> getProductCountByCategory();

    BigDecimal getTotalInventoryValue();

    BigDecimal getAverageProductPrice();

    List<Product> getLowStockProducts(int threshold);

    List<Product> getRecentProducts(int limit);
}
