package co.istad.reaksmey.ecommerce.features.products;

import co.istad.reaksmey.ecommerce.features.products.dto.CreateProductRequest;
import co.istad.reaksmey.ecommerce.features.products.dto.PatchProductRequest;
import co.istad.reaksmey.ecommerce.features.products.dto.ProductResponse;
import co.istad.reaksmey.ecommerce.features.products.dto.UpdateProductRequest;
import org.springframework.data.domain.Page;

public interface ProductService {

    // decare methods
    Page<ProductResponse> getAllProducts(int pageNumber, int pageSize);
    ProductResponse getProductByCode(String code);

    ProductResponse createNewProduct(CreateProductRequest createProductRequest);

    void deleteProductByCode(String code);

    ProductResponse updateProductByCode(UpdateProductRequest updateProductRequest, String code);

    ProductResponse patchByCode(PatchProductRequest patchProductRequest, String code);
}
