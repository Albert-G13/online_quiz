package kg.attractor.online_quiz_platform.dao;

import kg.attractor.online_quiz_platform.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Component
@RequiredArgsConstructor
public class UserDao {
    private final JdbcTemplate jdbcTemplate;
    private final KeyHolder keyHolder = new GeneratedKeyHolder();

    public void register(UserDto userDto) {
        String sql = "INSERT INTO users_table ( " +
                "username, " +
                "password, " +
                "email" +
                ")" +
                "VALUES (?,?,?)";
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, userDto.getUsername());
            ps.setString(2, userDto.getPassword());
            ps.setString(3, userDto.getEmail());
        return  ps;
        }, keyHolder);
    }

    public Integer findIdByUsername(String username) {
        String sql = "SELECT id FROM users_table WHERE username = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, username);
    }

}
