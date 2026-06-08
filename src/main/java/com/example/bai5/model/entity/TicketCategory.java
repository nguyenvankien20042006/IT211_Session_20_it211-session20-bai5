package com.example.bai5.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ticket_categories")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TicketCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    private Integer remainingQuantity;
    @ManyToOne
    @JoinColumn(name = "concert_id")
    private Concert concert;
}
