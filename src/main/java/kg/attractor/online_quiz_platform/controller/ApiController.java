package kg.attractor.online_quiz_platform.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import kg.attractor.online_quiz_platform.dto.*;
import kg.attractor.online_quiz_platform.model.QuizResult;
import kg.attractor.online_quiz_platform.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@Validated
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
    private final UserService userService;
    private final QuizService quizService;
    private final CategoryService categoryService;
    private final RatingService ratingService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerNewUser(@Valid  @RequestBody UserDto userDto){
        log.info("API register user: {}", userDto.getUsername());
        userService.register(userDto);
        return ResponseEntity.ok(userDto);
    }
    @PostMapping("/quizzes")
    public ResponseEntity<CreateQuizDto> createNewQuiz(@Valid @RequestBody CreateQuizDto createQuizDto){
        log.info("API create quiz: title='{}'", createQuizDto.getTitle());
        quizService.create(createQuizDto);
        return ResponseEntity.ok(createQuizDto);
    }
    @GetMapping("/quizzes")
    public ResponseEntity<List<QuizDto>> getPagedQuizzes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                quizService.getPaged(page, size)
        );
    }
    @GetMapping("/quizzes/{id}")
    public ResponseEntity<QuizDto> getQuizById(@PathVariable @Positive Integer id){
        return ResponseEntity.ok(quizService.getById(id));
    }
    @PostMapping("/quizzes/{quizId}/solve")
    public ResponseEntity<QuizResult> solveQuiz(
            @PathVariable Integer quizId,
            @Valid @RequestBody SolveQuizDto dto
    ) {
        log.info("API solve quiz {}", quizId);
        return ResponseEntity.ok(quizService.solve(quizId, dto));
    }

    @GetMapping("/quizzes/{quizId}/results")
    public ResponseEntity<QuizResultDto> getResults(
            @PathVariable Integer quizId
    ) {
        return ResponseEntity.ok(
                quizService.getResult(quizId)
        );
    }

    @PostMapping("/quizzes/{quizId}/rate")
    public ResponseEntity<Void> rateQuiz(
            @PathVariable @Positive Integer quizId,
            @RequestParam @Min(1) @Max(5) Integer rating
    ) {
        quizService.rateQuiz(quizId, rating);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/quizzes/{quizId}/leaderboard")
    public ResponseEntity<List<LeaderboardEntryDto>> getLeaderboard(
            @PathVariable Integer quizId
    ) {
        return ResponseEntity.ok(
                quizService.getLeaderboard(quizId)
        );
    }
    @GetMapping("/users/{userId}/statistics")
    public ResponseEntity<UserStatisticsDto> getUserStatistics(
            @PathVariable @Positive Integer userId
    ) {
        return ResponseEntity.ok(
                userService.getStatistics(userId)
        );
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryDto>> getCategories() {
        return ResponseEntity.ok(categoryService.getAll());
    }

    @GetMapping("/quizzes/category/{categoryId}")
    public ResponseEntity<List<QuizDto>> getQuizzesByCategory(
            @PathVariable Integer categoryId
    ) {
        return ResponseEntity.ok(
                quizService.getByCategory(categoryId)
        );
    }
    @GetMapping("/ratings")
    public ResponseEntity<List<UserRatingDto>> getGlobalRatings() {
        return ResponseEntity.ok(
                ratingService.getTopUsers()
        );
    }
}
