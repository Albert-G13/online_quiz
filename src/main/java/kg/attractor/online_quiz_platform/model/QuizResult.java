package kg.attractor.online_quiz_platform.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuizResult {
    private Integer id;
    private Integer score;
    private Integer userId;
    private Integer quizId;
    private Integer rating;
    private LocalDateTime completedAt;
}
