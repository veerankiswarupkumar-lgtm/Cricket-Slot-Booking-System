package com.example.cricket.service.impl;

import com.example.cricket.entity.Slot;
import com.example.cricket.exception.CustomException;
import com.example.cricket.repository.SlotRepository;
import com.example.cricket.service.SlotService;
import com.example.cricket.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SlotServiceImpl implements SlotService {

    @Autowired
    private SlotRepository slotRepository;

    @Override
    public Slot createSlot(Slot slot) {
        if (!DateUtil.isValidBookingDate(slot.getSlotDate())) {
            throw new CustomException("Slot date must be today or in the future", HttpStatus.BAD_REQUEST);
        }
        slot.setStatus(Slot.SlotStatus.AVAILABLE);
        return slotRepository.save(slot);
    }

    @Override
    public Slot getSlotById(Long id) {
        return slotRepository.findById(id)
                .orElseThrow(() -> new CustomException("Slot not found with id: " + id, HttpStatus.NOT_FOUND));
    }

    @Override
    public List<Slot> getSlotsByGround(Long groundId) {
        return slotRepository.findByGroundId(groundId);
    }

    @Override
    public List<Slot> getAvailableSlotsByGroundAndDate(Long groundId, LocalDate date) {
        return slotRepository.findByGroundIdAndSlotDate(groundId, date)
                .stream()
                .filter(s -> s.getStatus() == Slot.SlotStatus.AVAILABLE)
                .toList();
    }

    @Override
    public Slot updateSlot(Long id, Slot updatedSlot) {
        Slot existing = getSlotById(id);
        existing.setSlotDate(updatedSlot.getSlotDate());
        existing.setStartTime(updatedSlot.getStartTime());
        existing.setEndTime(updatedSlot.getEndTime());
        existing.setStatus(updatedSlot.getStatus());
        return slotRepository.save(existing);
    }

    @Override
    public void deleteSlot(Long id) {
        getSlotById(id);
        slotRepository.deleteById(id);
    }
}
