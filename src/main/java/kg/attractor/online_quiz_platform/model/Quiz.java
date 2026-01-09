package kg.attractor.online_quiz_platform.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Quiz {
    private Integer id;
    private String title;
    private String description;
    private Integer creatorId;
    private Integer categoryId;

}
