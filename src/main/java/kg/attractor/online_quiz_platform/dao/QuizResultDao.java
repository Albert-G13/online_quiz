package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.dto.LeaderboardEntryDto;
import kg.attractor.online_quiz_platform.dto.UserStatisticsDto;
import kg.attractor.online_quiz_platform.model.QuizResult;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class QuizResultDao {

    private final JdbcTemplate jdbcTemplate;

    public boolean exists(Integer userId, Integer quizId) {
        String sql = "SELECT COUNT(*) FROM quiz_results WHERE user_id=? AND quiz_id=?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userId, quizId);
        return count != null && count > 0;
    }

    public void save(QuizResult result) {
        String sql = """
            INSERT INTO quiz_results (score, rating, user_id, quiz_id, completed_at)
            VALUES (?,?,?,?,?)
        """;

        jdbcTemplate.update(
                sql,
                result.getScore(),
                result.getRating(),
                result.getUserId(),
                result.getQuizId(),
                result.getCompletedAt()
        );
    }

    public QuizResult findByUserAndQuiz(Integer userId, Integer quizId) {
        String sql = """
            SELECT *
            FROM quiz_results
            WHERE user_id = ? AND quiz_id = ?
        """;

        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(QuizResult.class),
                userId,
                quizId
        );
    }

    public void updateRating(Integer userId, Integer quizId, Integer rating) {
        String sql = """
            UPDATE quiz_results
            SET rating = ?
            WHERE user_id = ? AND quiz_id = ?
        """;

        jdbcTemplate.update(sql, rating, userId, quizId);
    }

    public int countQuestions(Integer quizId) {
        String sql = "SELECT COUNT(*) FROM questions WHERE quiz_id = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, quizId);
    }

    public List<LeaderboardEntryDto> getLeaderboard(Integer quizId) {

        String sql = """
        SELECT
            u.username,
            qr.score,
            qr.rating
        FROM quiz_results qr
        JOIN users_table u ON qr.user_id = u.id
        WHERE qr.quiz_id = ?
        ORDER BY qr.score DESC, qr.completed_at ASC
    """;

        List<LeaderboardEntryDto> list =
                jdbcTemplate.query(sql, (rs, rowNum) ->
                                LeaderboardEntryDto.builder()
                                        .username(rs.getString("username"))
                                        .score(rs.getInt("score"))
                                        .rating(rs.getInt("rating"))
                                        .build(),
                        quizId
                );

        for (int i = 0; i < list.size(); i++) {
            list.get(i).setPosition(i + 1);
        }

        return list;
    }

    public UserStatisticsDto getUserStatistics(Integer userId) {

        String sql = """
        SELECT
            COUNT(*) AS quizzesCompleted,
            AVG(rating) AS averageRating,
            COALESCE(SUM(score), 0) AS totalScore
        FROM quiz_results
        WHERE user_id = ?
    """;

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) ->
                        UserStatisticsDto.builder()
                                .userId(userId)
                                .quizzesCompleted(rs.getInt("quizzesCompleted"))
                                .averageRating(rs.getDouble("averageRating"))
                                .totalScore(rs.getInt("totalScore"))
                                .build(),
                userId
        );
    }

}


