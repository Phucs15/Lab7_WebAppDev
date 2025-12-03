package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    private final ProductService productService;
    private static final int LOW_STOCK_THRESHOLD = 10;
    private static final int RECENT_PRODUCTS_LIMIT = 5;

    @Autowired
    public DashboardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String showDashboard(Model model) {

        long totalCount = productService.getTotalProductCount();
        Map<String, Long> countByCategory = productService.getProductCountByCategory();
        BigDecimal totalValue = productService.getTotalInventoryValue();
        BigDecimal averagePrice = productService.getAverageProductPrice();
        List<Product> lowStockProducts = productService.getLowStockProducts(LOW_STOCK_THRESHOLD);
        List<Product> recentProducts = productService.getRecentProducts(RECENT_PRODUCTS_LIMIT);

        model.addAttribute("totalCount", totalCount);
        model.addAttribute("countByCategory", countByCategory);

        model.addAttribute("totalValue", totalValue != null ? totalValue : BigDecimal.ZERO);
        model.addAttribute("averagePrice", averagePrice != null ? averagePrice : BigDecimal.ZERO);
        model.addAttribute("lowStockProducts", lowStockProducts);
        model.addAttribute("lowStockThreshold", LOW_STOCK_THRESHOLD);
        model.addAttribute("recentProducts", recentProducts);

        return "dashboard";
    }
}