package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryDao {

    private final JdbcTemplate jdbcTemplate;

    public List<Category> getAll() {
        return jdbcTemplate.query(
                "SELECT * FROM categories",
                new BeanPropertyRowMapper<>(Category.class)
        );
    }
}

