package kg.attractor.online_quiz_platform.service.impl;

import kg.attractor.online_quiz_platform.dao.OptionDao;
import kg.attractor.online_quiz_platform.dao.QuestionDao;
import kg.attractor.online_quiz_platform.dao.QuizDao;
import kg.attractor.online_quiz_platform.dao.QuizResultDao;
import kg.attractor.online_quiz_platform.dto.*;
import kg.attractor.online_quiz_platform.exceptions.QuizNotFoundException;
import kg.attractor.online_quiz_platform.model.Option;
import kg.attractor.online_quiz_platform.model.Question;
import kg.attractor.online_quiz_platform.model.Quiz;
import kg.attractor.online_quiz_platform.model.QuizResult;
import kg.attractor.online_quiz_platform.service.QuizService;
import kg.attractor.online_quiz_platform.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {
    private final QuizDao quizDao;
    private final QuestionDao questionDao;
    private final OptionDao optionDao;
    private final QuizResultDao quizResultDao;
    private final UserService userService;

    @Override
    public QuizResult solve(Integer quizId, SolveQuizDto dto) {

        Integer userId = userService.getCurrentUserId();
        log.info("User {} started quiz {}", userId, quizId);

        if (quizResultDao.exists(userId, quizId)) {
            throw new IllegalStateException("Quiz already solved");
        }

        Set<Integer> correctOptions = new HashSet<>(optionDao.correctOptions(quizId));

        long score = dto.getAnswers().stream()
                .filter(a -> correctOptions.contains(a.getOptionId()))
                .count();

        QuizResult result = QuizResult.builder()
                .quizId(quizId)
                .userId(userId)
                .score((int) score)
                .completedAt(LocalDateTime.now())
                .build();

        quizResultDao.save(result);

        log.info("User {} finished quiz {} with score {}",
                userId, quizId, score);

        return result;
    }


    @Override
    public void create(CreateQuizDto createQuizDto) {
        Quiz quiz = Quiz.builder()
                .title(createQuizDto.getTitle())
                .description(createQuizDto.getDescription())
                .creatorId(createQuizDto.getCreatorId())
                .build();

        quizDao.create(quiz);

        for (CreateQuestionDto qDto : createQuizDto.getQuestions()) {
            Question question = Question.builder()
                    .questionText(qDto.getQuestionText())
                    .quizId(quiz.getId())
                    .build();

            int questionId = questionDao.save(question);

            List<Option> options = qDto.getOptions().stream()
                    .map(o -> Option.builder()
                            .optionText(o.getOptionText())
                            .isCorrect(o.isCorrect())
                            .questionId(questionId)
                            .build())
                    .toList();

            optionDao.saveAll(options);
        }
    }

    @Override
    public List<QuizDto> getList() {
        return quizDao.getList().stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    public QuizDto getById(Integer id) {
        return quizDao.getById(id)
                .map(this::convertToDto)
                .orElseThrow(QuizNotFoundException::new);
    }

    @Override
    public QuizResultDto getResult(Integer quizId) {
        Integer userId = userService.getCurrentUserId();

        QuizResult result = quizResultDao.findByUserAndQuiz(userId, quizId);
        int totalQuestions = quizResultDao.countQuestions(quizId);

        return QuizResultDto.builder()
                .quizId(quizId)
                .userId(userId)
                .score(result.getScore())
                .rating(result.getRating())
                .totalQuestions(totalQuestions)
                .build();
    }

    @Override
    public void rateQuiz(Integer quizId, Integer rating) {

        Integer userId = userService.getCurrentUserId();

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        quizResultDao.updateRating(userId, quizId, rating);
    }

    @Override
    public List<LeaderboardEntryDto> getLeaderboard(Integer quizId) {
        return quizResultDao.getLeaderboard(quizId);
    }

    @Override
    public List<QuizDto> getByCategory(Integer categoryId) {
        return quizDao.getByCategory(categoryId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    public List<QuizDto> getPaged(int page, int size) {
        return quizDao.getPaged(page, size)
                .stream()
                .map(this::convertToDto)
                .toList();
    }


    private QuizDto convertToDto(Quiz quiz){
        return QuizDto.builder()
                .id(quiz.getId())
                .title(quiz.getTitle())
                .description(quiz.getDescription())
                .creatorId(quiz.getCreatorId())
                .build();
    }
}
