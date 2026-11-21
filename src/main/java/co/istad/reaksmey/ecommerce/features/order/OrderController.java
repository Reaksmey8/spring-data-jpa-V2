package co.istad.reaksmey.ecommerce.features.order;

import co.istad.reaksmey.ecommerce.features.order.dto.CreateOrderRequest;
import co.istad.reaksmey.ecommerce.features.order.dto.OrderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createNew(
           @Valid @RequestBody CreateOrderRequest createOrderRequest,
           @AuthenticationPrincipal Jwt jwt
    ){
        return orderService.createNew(createOrderRequest, jwt);
    }

}
