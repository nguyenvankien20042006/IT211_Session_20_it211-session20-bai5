package com.example.bai5.service;

import com.example.bai5.model.dto.request.CheckoutRequest;
import com.example.bai5.model.dto.request.QrRequest;
import com.example.bai5.model.dto.response.QrResponse;
import com.example.bai5.model.entity.BookingItem;
import com.example.bai5.model.entity.BookingOrder;
import com.example.bai5.model.entity.TicketCategory;
import com.example.bai5.repository.BookingItemRepository;
import com.example.bai5.repository.BookingOrderRepository;
import com.example.bai5.repository.TicketCategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final TicketCategoryRepository ticketRepository;
    private final BookingOrderRepository orderRepository;
    private final BookingItemRepository itemRepository;
    private final QrGeneratorClient qrGeneratorClient;

    public BookingOrder checkout(
            CheckoutRequest request
    ) {

        List<TicketCategory> tickets =
                request.getItems()
                        .stream()

                        .map(item ->
                                ticketRepository
                                        .findById(
                                                item.getTicketCategoryId()
                                        )
                                        .orElseThrow())

                        .toList();

        double totalAmount =
                request.getItems()
                        .stream()

                        .mapToDouble(item -> {

                            TicketCategory ticket =
                                    ticketRepository
                                            .findById(
                                                    item.getTicketCategoryId()
                                            )
                                            .orElseThrow();

                            return ticket.getPrice()
                                    * item.getQuantity();
                        })
                        .sum();

        BookingOrder order = new BookingOrder();

        order.setTotalAmount(totalAmount);

        order = orderRepository.save(order);

        BookingOrder finalOrder = order;

        List<BookingItem> bookingItems =
                request.getItems()
                        .stream()
                        .map(item -> {

                            TicketCategory ticket =
                                    ticketRepository
                                            .findById(
                                                    item.getTicketCategoryId()
                                            )
                                            .orElseThrow();

                            ticket.setRemainingQuantity(
                                    ticket.getRemainingQuantity()
                                            - item.getQuantity()
                            );

                            BookingItem bookingItem =
                                    new BookingItem();

                            bookingItem.setOrder(finalOrder);

                            bookingItem.setTicketCategory(ticket);

                            bookingItem.setQuantity(
                                    item.getQuantity()
                            );

                            bookingItem.setSubTotal(
                                    ticket.getPrice()
                                            * item.getQuantity()
                            );

                            return bookingItem;
                        })
                        .toList();

        itemRepository.saveAll(bookingItems);

        try {
            QrResponse qrResponse =
                    qrGeneratorClient.generateQr(
                            new QrRequest(
                                    order.getId(),
                                    "fan@gmail.com"
                            )
                    );
            order.setQrCodeUrl(
                    qrResponse.getQrUrl()
            );
            order.setStatus(
                    "SUCCESS"
            );
        } catch (Exception e) {
            order.setQrCodeUrl(null);

            order.setStatus(
                    "PENDING_QR"
            );
        }
        return orderRepository.save(order);
    }
}