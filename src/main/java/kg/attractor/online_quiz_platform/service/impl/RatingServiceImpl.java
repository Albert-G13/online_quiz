package kg.attractor.online_quiz_platform.service.impl;

import kg.attractor.online_quiz_platform.dao.RatingDao;
import kg.attractor.online_quiz_platform.dto.UserRatingDto;
import kg.attractor.online_quiz_platform.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final RatingDao ratingDao;

    @Override
    public List<UserRatingDto> getTopUsers() {
        return ratingDao.getTopUsers();
    }
}

