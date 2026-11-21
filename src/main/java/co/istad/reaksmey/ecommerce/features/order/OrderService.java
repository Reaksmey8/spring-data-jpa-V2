package co.istad.reaksmey.ecommerce.features.order;

import co.istad.reaksmey.ecommerce.features.category.dto.CreateCategoryRequest;
import co.istad.reaksmey.ecommerce.features.order.dto.CreateOrderRequest;
import co.istad.reaksmey.ecommerce.features.order.dto.OrderResponse;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {

    public OrderResponse createNew(CreateOrderRequest createOrderRequest, Jwt jwt);

}
