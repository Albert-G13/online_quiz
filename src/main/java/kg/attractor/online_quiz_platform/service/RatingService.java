package kg.attractor.online_quiz_platform.service;

import kg.attractor.online_quiz_platform.dto.UserRatingDto;

import java.util.List;

public interface RatingService {
    List<UserRatingDto> getTopUsers();
}

