package com.example.cricket.repository;

import com.example.cricket.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findBySlotId(Long slotId);
    List<Booking> findByUserIdAndStatus(Long userId, Booking.BookingStatus status);
    boolean existsBySlotIdAndStatus(Long slotId, Booking.BookingStatus status);
}
