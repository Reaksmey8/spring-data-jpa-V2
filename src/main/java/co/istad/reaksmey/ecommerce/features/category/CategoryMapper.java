package co.istad.reaksmey.ecommerce.features.category;

import co.istad.reaksmey.ecommerce.features.category.dto.CategoryResponse;
import co.istad.reaksmey.ecommerce.features.category.dto.CreateCategoryRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // request into domain
    Category mapCreateCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    // domain to DTO
    CategoryResponse mapCategoryToCategoryResponse(Category category);

}
