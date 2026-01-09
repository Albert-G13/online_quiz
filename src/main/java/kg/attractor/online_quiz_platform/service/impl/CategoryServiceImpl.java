package kg.attractor.online_quiz_platform.service.impl;

import kg.attractor.online_quiz_platform.dao.CategoryDao;
import kg.attractor.online_quiz_platform.dto.CategoryDto;
import kg.attractor.online_quiz_platform.model.Category;
import kg.attractor.online_quiz_platform.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryDao categoryDao;

    @Override
    public @Nullable List<CategoryDto> getAll() {
        List<Category> categories = categoryDao.getAll();
        return categories.stream().map(this::convertToDto).toList();
    }

    private CategoryDto convertToDto(Category category){
        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
