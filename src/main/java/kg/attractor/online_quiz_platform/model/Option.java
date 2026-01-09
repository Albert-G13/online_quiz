package kg.attractor.online_quiz_platform.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Option {
    private Integer id;
    private String optionText;
    private boolean isCorrect;
    private Integer questionId;
}
