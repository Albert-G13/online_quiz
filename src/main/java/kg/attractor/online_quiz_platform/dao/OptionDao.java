package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.model.Option;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OptionDao {
    private final JdbcTemplate jdbcTemplate;

    public void saveAll(List<Option> options) {
        String sql = "INSERT INTO options (option_text, is_correct, question_id) VALUES (?,?,?)";

        jdbcTemplate.batchUpdate(sql, options, options.size(),
                (ps, option) -> {
                    ps.setString(1, option.getOptionText());
                    ps.setBoolean(2, option.isCorrect());
                    ps.setInt(3, option.getQuestionId());
                });
    }

    public List<Integer> correctOptions(Integer quizId){
        String sql = """
        SELECT o.id
        FROM options o
        JOIN questions q ON o.question_id = q.id
        WHERE q.quiz_id = ? AND o.is_correct = true
    """;

        return jdbcTemplate.queryForList(sql, Integer.class, quizId);
    }
}

