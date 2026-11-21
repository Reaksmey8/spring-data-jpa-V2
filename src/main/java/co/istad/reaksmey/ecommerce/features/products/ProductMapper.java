package co.istad.reaksmey.ecommerce.features.products;

import co.istad.reaksmey.ecommerce.features.products.dto.PatchProductRequest;
import co.istad.reaksmey.ecommerce.features.products.dto.ProductResponse;
import co.istad.reaksmey.ecommerce.features.products.dto.UpdateProductRequest;
import org.mapstruct.*;

//@Component
@Mapper(componentModel = "spring")
public interface ProductMapper {

    // Using mapstruct
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void patchProductResponseToProduct(PatchProductRequest patchProductRequest,
                                       @MappingTarget Product product);

    void updateProductResponseToProduct(UpdateProductRequest updateProductRequest,
                                        @MappingTarget Product product);

    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse productToProductResponse(Product product);


//    public void updateProductResponseToProduct(UpdateProductRequest updateProductRequest, Product product){
//        product.setName(updateProductRequest.name());
//        product.setPrice(updateProductRequest.price());
//        product.setQty(updateProductRequest.qty());
//        product.setDescription(updateProductRequest.description());
//    }

//    public ProductResponse productToProductResponse(Product product){
//
//        return ProductResponse.builder()
//                .code(product.getCode())
//                .name(product.getName())
//                .price(product.getPrice())
//                .qty(product.getQty())
//                .description(product.getDescription())
//                .isAvailable(product.getIsAvailable())
//                .categoryName(product.getCategory().getName())
//                .build();
//    }


}
