package com.example.bai5.model.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QrRequest {
    private Long orderId;
    private String email;
}
