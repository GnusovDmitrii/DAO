package ru.netology.dao.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository  // Эта аннотация важна - она говорит Spring создать бин этого класса
public class ProductRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final String selectProductScript;

    @Autowired
    public ProductRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.selectProductScript = read("select_product_by_name.sql");
        System.out.println("✓ Репозиторий создан");
    }

    public List<String> getProductNamesByName(String name) {
        System.out.println("▶ Поиск продуктов для: " + name);

        Map<String, Object> params = new HashMap<>();
        params.put("name", name);

        return namedParameterJdbcTemplate.queryForList(
                selectProductScript,
                params,
                String.class
        );
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {

            return bufferedReader.lines().collect(Collectors.joining("\n"));

        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать файл: " + scriptFileName, e);
        }
    }
}