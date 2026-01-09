package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.model.Quiz;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class QuizDao {
    private final JdbcTemplate jdbcTemplate;
    private final KeyHolder keyHolder = new GeneratedKeyHolder();

    public void create(Quiz quiz) {
        String sql = "INSERT INTO QUIZZES (title, description, creator_id)" +
                "VALUES ( ?,?,? )";
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, quiz.getTitle());
            ps.setString(2, quiz.getDescription());
            ps.setInt(3, quiz.getCreatorId());
            return ps;
        }, keyHolder);
        quiz.setId(keyHolder.getKey().intValue());
    }

    public List<Quiz> getList() {
        String sql = "SELECT * FROM QUIZZES";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Quiz.class));
    }

    public Optional<Quiz> getById(Integer id) {
        String sql = "SELECT * FROM QUIZZES WHERE ID = ?";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(
                                sql,
                                new BeanPropertyRowMapper<>(Quiz.class),
                                id
                        )
                )
        );
    }
    public List<Quiz> getByCategory(Integer categoryId) {
        return jdbcTemplate.query(
                "SELECT * FROM quizzes WHERE category_id = ?",
                new BeanPropertyRowMapper<>(Quiz.class),
                categoryId
        );
    }
    public List<Quiz> getPaged(int page, int size) {
        int offset = page * size;

        String sql = """
        SELECT *
        FROM quizzes
        ORDER BY id
        LIMIT ? OFFSET ?
    """;

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Quiz.class),
                size,
                offset
        );
    }

}
