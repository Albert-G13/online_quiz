package kg.attractor.online_quiz_platform.service.impl;

import kg.attractor.online_quiz_platform.dao.QuizResultDao;
import kg.attractor.online_quiz_platform.dao.UserDao;
import kg.attractor.online_quiz_platform.dto.UserDto;
import kg.attractor.online_quiz_platform.dto.UserStatisticsDto;
import kg.attractor.online_quiz_platform.service.UserService;
import kg.attractor.online_quiz_platform.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;
    private final QuizResultDao quizResultDao;
    @Override
    public void register(UserDto userDto) {
        log.info("Registering new user '{}'", userDto.getUsername());
        userDao.register(userDto);
        log.info("User '{}' successfully registered", userDto.getUsername());
    }

    @Override
    public UserStatisticsDto getStatistics(Integer userId) {
        log.info("Fetching statistics for user {}", userId);
        return quizResultDao.getUserStatistics(userId);
    }

    @Override
    public Integer getCurrentUserId() {
        String username = SecurityUtils.getCurrentUsername();
        return userDao.findIdByUsername(username);
    }


}
