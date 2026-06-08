package com.example.bai5.controller;

import com.example.bai5.model.entity.TicketCategory;
import com.example.bai5.service.TicketCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/concert/tickets")
@RequiredArgsConstructor
public class TicketCategoryController {
    private final TicketCategoryService ticketCategoryService;

    @GetMapping("/available")
    public ResponseEntity<Map<String, List<TicketCategory>>> availableTicketCategories() {
        return new ResponseEntity<>(ticketCategoryService.availableTicketCategories(), HttpStatus.OK);
    }
}
