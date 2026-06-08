package com.example.bai5.model.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutItemRequest {
    private Long ticketCategoryId;
    private Integer quantity;

}
