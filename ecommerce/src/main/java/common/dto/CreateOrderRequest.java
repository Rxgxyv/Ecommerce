package common.dto;

import OrderService.DTOs.OrderItemRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CreateOrderRequest {
    @NotNull
    private String currency;

    @Valid
    @NotEmpty
    private List<OrderItemRequest> items;
}
