package co.istad.reaksmey.ecommerce.features.order;

import co.istad.reaksmey.ecommerce.features.order.dto.CreateOrderRequest;
import co.istad.reaksmey.ecommerce.features.order.dto.OrderLineDto;
import co.istad.reaksmey.ecommerce.features.order.dto.OrderResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    Order mapCreateOrderRequestToOrder(CreateOrderRequest createOrderRequest);
    @Mapping(source = "orderAt", target = "orderedAt")
    @Mapping(source = "orderBy", target = "orderedBy")
    OrderResponse mapOrderToOrderResponse(Order order);

    default List<OrderLineDto> mapOrderLineToOrderDto(List<OrderLine> orderLine){
        return orderLine.stream()
                .map( orderLines -> OrderLineDto.builder()
                        .productCode(orderLines.getProduct().getCode())
                        .qty(orderLines.getQty())
                        .discount(orderLines.getDiscount())
                        .build())
                .collect(Collectors.toList());


    }

}
