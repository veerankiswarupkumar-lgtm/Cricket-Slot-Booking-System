package com.example.cricket.service;

import com.example.cricket.dto.request.BookingRequest;
import com.example.cricket.dto.response.BookingResponse;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(BookingRequest request, String username);
    BookingResponse getBookingById(Long id);
    List<BookingResponse> getBookingsByUser(String username);
    List<BookingResponse> getAllBookings();
    BookingResponse cancelBooking(Long id, String username);
}
