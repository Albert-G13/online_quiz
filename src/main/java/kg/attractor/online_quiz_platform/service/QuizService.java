package kg.attractor.online_quiz_platform.service;

import kg.attractor.online_quiz_platform.dto.*;
import kg.attractor.online_quiz_platform.model.QuizResult;

import java.util.List;

public interface QuizService {
    QuizResult solve(Integer quizId, SolveQuizDto dto);

    void create(CreateQuizDto createQuizDto);

    List<QuizDto> getList();

    QuizDto getById(Integer id);

    QuizResultDto getResult(Integer quizId);

    void rateQuiz(Integer quizId, Integer rating);

    List<LeaderboardEntryDto> getLeaderboard(Integer quizId);

    List<QuizDto> getByCategory(Integer categoryId);

    List<QuizDto> getPaged(int page, int size);

}
