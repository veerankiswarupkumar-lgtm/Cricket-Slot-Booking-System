package com.example.cricket.service.impl;

import com.example.cricket.dto.request.BookingRequest;
import com.example.cricket.dto.response.BookingResponse;
import com.example.cricket.entity.Booking;
import com.example.cricket.entity.Slot;
import com.example.cricket.entity.User;
import com.example.cricket.exception.CustomException;
import com.example.cricket.repository.BookingRepository;
import com.example.cricket.service.BookingService;
import com.example.cricket.service.SlotService;
import com.example.cricket.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SlotService slotService;

    @Autowired
    private UserService userService;

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request, String username) {
        User user = userService.getUserByUsername(username);
        Slot slot = slotService.getSlotById(request.getSlotId());

        if (slot.getStatus() != Slot.SlotStatus.AVAILABLE) {
            throw new CustomException("Slot is not available for booking", HttpStatus.CONFLICT);
        }

        slot.setStatus(Slot.SlotStatus.BOOKED);

        Booking booking = Booking.builder()
                .user(user)
                .slot(slot)
                .status(Booking.BookingStatus.CONFIRMED)
                .totalPrice(slot.getGround().getPricePerSlot())
                .notes(request.getNotes())
                .build();

        Booking saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new CustomException("Booking not found with id: " + id, HttpStatus.NOT_FOUND));
        return mapToResponse(booking);
    }

    @Override
    public List<BookingResponse> getBookingsByUser(String username) {
        User user = userService.getUserByUsername(username);
        return bookingRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long id, String username) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new CustomException("Booking not found with id: " + id, HttpStatus.NOT_FOUND));

        if (!booking.getUser().getUsername().equals(username)) {
            throw new CustomException("You are not authorized to cancel this booking", HttpStatus.FORBIDDEN);
        }

        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new CustomException("Booking is already cancelled", HttpStatus.BAD_REQUEST);
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.getSlot().setStatus(Slot.SlotStatus.AVAILABLE);

        bookingRepository.save(booking);
        return mapToResponse(booking);
    }

    private BookingResponse mapToResponse(Booking booking) {
        return BookingResponse.builder()
                .bookingId(booking.getId())
                .username(booking.getUser().getUsername())
                .groundName(booking.getSlot().getGround().getName())
                .groundLocation(booking.getSlot().getGround().getLocation())
                .slotDate(booking.getSlot().getSlotDate())
                .startTime(booking.getSlot().getStartTime())
                .endTime(booking.getSlot().getEndTime())
                .bookingTime(booking.getBookingTime())
                .status(booking.getStatus())
                .totalPrice(booking.getTotalPrice())
                .notes(booking.getNotes())
                .build();
    }
}
