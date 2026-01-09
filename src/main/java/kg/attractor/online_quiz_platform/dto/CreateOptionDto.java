package kg.attractor.online_quiz_platform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOptionDto {
    @NotBlank
    @Size(max = 255)
    private String optionText;

    private boolean isCorrect;
}

