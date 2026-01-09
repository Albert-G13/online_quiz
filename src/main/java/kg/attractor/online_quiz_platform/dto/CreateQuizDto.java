package kg.attractor.online_quiz_platform.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateQuizDto {
    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Integer creatorId;

    @NotEmpty
    @Valid
    private List<CreateQuestionDto> questions;
}

