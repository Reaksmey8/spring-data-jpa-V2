package co.istad.reaksmey.ecommerce.features.category;

import co.istad.reaksmey.ecommerce.features.category.dto.CategoryResponse;
import co.istad.reaksmey.ecommerce.features.category.dto.CreateCategoryRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface CategoryService {

    Page<CategoryResponse> findAll(int pageNumber, int pageSize);

    CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);

}
