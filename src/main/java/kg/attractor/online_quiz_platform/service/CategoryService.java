package kg.attractor.online_quiz_platform.service;

import kg.attractor.online_quiz_platform.dto.CategoryDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface CategoryService {
    @Nullable List<CategoryDto> getAll();
}
