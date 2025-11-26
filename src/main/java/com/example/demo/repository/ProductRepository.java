package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Lấy tất cả sản phẩm theo category
    List<Product> findByCategoryId(Long categoryId);
    
    // Lấy 10 sản phẩm có số lượng bán nhiều nhất
    @Query("SELECT p FROM Product p ORDER BY p.soldQuantity DESC")
    List<Product> findTop10BySoldQuantity();
    
    // Lấy 10 sản phẩm được tạo trong vòng 7 ngày
    @Query("SELECT p FROM Product p WHERE p.createdAt >= :fromDate ORDER BY p.createdAt DESC")
    List<Product> findProductsCreatedWithinDays(@Param("fromDate") LocalDateTime fromDate);
}
