package com.example.bai5.service;

import com.example.bai5.model.entity.TicketCategory;
import com.example.bai5.repository.TicketCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketCategoryService {
    private final TicketCategoryRepository ticketCategoryRepository;

    public Map<String, List<TicketCategory>> availableTicketCategories() {
        Map<String, List<TicketCategory>> result =
                ticketCategoryRepository.findAll()
                        .stream()
                        .filter(ticket ->
                                ticket.getRemainingQuantity() > 0)
                        .collect(
                                Collectors.groupingBy(
                                        ticket ->
                                                ticket.getConcert().getName()
                                )
                        );
        return result;
    }
}
