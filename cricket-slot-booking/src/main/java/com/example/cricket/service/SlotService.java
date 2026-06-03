package com.example.cricket.service;

import com.example.cricket.entity.Slot;

import java.time.LocalDate;
import java.util.List;

public interface SlotService {
    Slot createSlot(Slot slot);
    Slot getSlotById(Long id);
    List<Slot> getSlotsByGround(Long groundId);
    List<Slot> getAvailableSlotsByGroundAndDate(Long groundId, LocalDate date);
    Slot updateSlot(Long id, Slot slot);
    void deleteSlot(Long id);
}
