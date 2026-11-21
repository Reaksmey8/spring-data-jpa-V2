package co.istad.reaksmey.ecommerce.features.category;

import co.istad.reaksmey.ecommerce.features.category.dto.CategoryResponse;
import co.istad.reaksmey.ecommerce.features.category.dto.CreateCategoryRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    public final CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createNew(
            @Valid @RequestBody CreateCategoryRequest createCategoryRequest
    ){
        return categoryService.createNew(createCategoryRequest);
    }

    @GetMapping
    public Page<CategoryResponse> findAll(
           @RequestParam(required = false, defaultValue = "0") int pageNumber,
           @RequestParam(required = false, defaultValue = "25") int pageSize)
    {
        return categoryService.findAll(pageNumber, pageSize);
    }

}
