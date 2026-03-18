package ru.netology.dao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.dao.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    @Autowired
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
        System.out.println("✓ Контроллер создан");
    }

    @GetMapping("/fetch-product")
    public List<String> fetchProduct(@RequestParam("name") String name) {
        System.out.println("\n▶ Получен запрос для имени: " + name);
        List<String> products = productRepository.getProductNamesByName(name);
        System.out.println("◀ Отправляем ответ: " + products + "\n");
        return products;
    }
}