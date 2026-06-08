package com.example.bai5.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "booking_orders")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class BookingOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double totalAmount;
    private String qrCodeUrl;
    private String status;
    @ManyToOne
    @JoinColumn(name = "fan_id")
    private FanAccount fan;
}
