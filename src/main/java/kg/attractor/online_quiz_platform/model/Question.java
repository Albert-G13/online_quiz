package kg.attractor.online_quiz_platform.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Question {
    private Integer id;
    private String questionText;
    private Integer quizId;
}
