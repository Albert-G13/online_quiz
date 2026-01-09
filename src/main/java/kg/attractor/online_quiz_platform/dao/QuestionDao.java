package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.model.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.Statement;


@Component
@RequiredArgsConstructor
public class QuestionDao {
    private final JdbcTemplate jdbcTemplate;

    public int save(Question question) {
        String sql = "INSERT INTO questions (question_text, quiz_id) VALUES (?,?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, question.getQuestionText());
            ps.setInt(2, question.getQuizId());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }
}
