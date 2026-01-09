package kg.attractor.online_quiz_platform.service;

import kg.attractor.online_quiz_platform.dto.UserDto;
import kg.attractor.online_quiz_platform.dto.UserStatisticsDto;

public interface UserService {
    void register(UserDto userDto);

    UserStatisticsDto getStatistics(Integer userId);

    Integer getCurrentUserId();
}
