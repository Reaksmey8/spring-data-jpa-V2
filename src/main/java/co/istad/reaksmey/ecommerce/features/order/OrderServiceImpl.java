package co.istad.reaksmey.ecommerce.features.order;

import co.istad.reaksmey.ecommerce.features.order.dto.CreateOrderRequest;
import co.istad.reaksmey.ecommerce.features.order.dto.OrderResponse;
import co.istad.reaksmey.ecommerce.features.products.Product;
import co.istad.reaksmey.ecommerce.features.products.ProductRepository;
import co.istad.reaksmey.ecommerce.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.w3c.dom.stylesheets.LinkStyle;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse createNew(CreateOrderRequest createOrderRequest) {

//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        IO.println("auth: " + auth);
//
//        Jwt jwt = (Jwt) auth.getPrincipal();
//        IO.println("jwt: "+ jwt.getSubject());

        List<OrderLine> validOrderLines = new ArrayList<>();
        final Order order = orderMapper.mapCreateOrderRequestToOrder(createOrderRequest);

        //Validation Product code
        boolean isValid = createOrderRequest.orderLines().stream()
                .allMatch(orderLineDto -> {
                    boolean isExisting = productRepository.existsById(orderLineDto.productCode());
                    if(isExisting) {
                        Product validProduct = productRepository.findById(orderLineDto.productCode())
                                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
                        OrderLine orderLine = new OrderLine();
                        orderLine.setProduct(validProduct);
                        orderLine.setQty(orderLineDto.qty());
                        orderLine.setDiscount(orderLineDto.discount());
                        orderLine.setOrder(order);

                        validOrderLines.add(orderLine);
                    }
                    return isExisting;
                });



        if (!isValid)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Product Item is invalid");

        // System data generation
        order.setOrderAt(Instant.now());
        order.setIsDeleted(false);
        order.setOrderBy(AuthUtils.extractUserId());
//        order.setOrderBy(jwt.getClaimAsString("preferred_username"));
        order.setOrderLines(validOrderLines);

        Order saveOrder = orderRepository.save(order);

        return orderMapper.mapOrderToOrderResponse(saveOrder);
    }
}
