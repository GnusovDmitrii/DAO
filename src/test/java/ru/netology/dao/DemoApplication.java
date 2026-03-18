package ru.netology.dao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(DemoApplication.class);
        Environment env = app.run(args).getEnvironment();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 ПРИЛОЖЕНИЕ ЗАПУЩЕНО УСПЕШНО!");
        System.out.println("=".repeat(60));
        System.out.println("📝 Тестовые данные:");
        System.out.println("   - Имена покупателей: Ivan, Maria, Alexey, Elena, Dmitry");
        System.out.println("   - Каждый покупатель имеет несколько заказов");
        System.out.println("\n🌐 Эндпоинты:");
        System.out.println("   ▶ GET http://localhost:" + env.getProperty("server.port", "8080") + "/products/fetch-product?name=Ivan");
        System.out.println("   ▶ GET http://localhost:" + env.getProperty("server.port", "8080") + "/products/fetch-product?name=Alexey");
        System.out.println("   ▶ GET http://localhost:" + env.getProperty("server.port", "8080") + "/products/fetch-product?name=Maria");
        System.out.println("\n🗄️  H2 Database Console:");
        System.out.println("   ▶ http://localhost:" + env.getProperty("server.port", "8080") + "/h2-console");
        System.out.println("   ▶ JDBC URL: jdbc:h2:mem:testdb");
        System.out.println("   ▶ User Name: sa");
        System.out.println("   ▶ Password: (пусто)");
        System.out.println("=".repeat(60) + "\n");
    }
}