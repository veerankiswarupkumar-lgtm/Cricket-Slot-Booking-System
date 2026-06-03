package com.example.cricket.repository;

import com.example.cricket.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByGroundId(Long groundId);
    List<Slot> findByGroundIdAndSlotDate(Long groundId, LocalDate slotDate);
    List<Slot> findByGroundIdAndStatus(Long groundId, Slot.SlotStatus status);
    List<Slot> findBySlotDateAndStatus(LocalDate slotDate, Slot.SlotStatus status);
}
