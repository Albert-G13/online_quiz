package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.dto.UserRatingDto;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RatingDao {

    private final JdbcTemplate jdbcTemplate;

    public List<UserRatingDto> getTopUsers() {

        String sql = """
            SELECT
                u.id           AS userId,
                u.username     AS username,
                SUM(qr.score)  AS totalScore,
                AVG(qr.rating) AS averageRating
            FROM quiz_results qr
            JOIN users_table u ON qr.user_id = u.id
            GROUP BY u.id, u.username
            ORDER BY totalScore DESC
        """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> UserRatingDto.builder()
                        .userId(rs.getInt("userId"))
                        .username(rs.getString("username"))
                        .totalScore(rs.getInt("totalScore"))
                        .averageRating(rs.getDouble("averageRating"))
                        .build()
        );
    }
}

