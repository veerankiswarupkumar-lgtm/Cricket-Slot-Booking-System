package com.example.cricket.controller;

import com.example.cricket.dto.response.ApiResponse;
import com.example.cricket.entity.Ground;
import com.example.cricket.entity.Slot;
import com.example.cricket.service.GroundService;
import com.example.cricket.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @Autowired
    private GroundService groundService;

    @GetMapping("/ground/{groundId}")
    public ResponseEntity<ApiResponse<List<Slot>>> getSlotsByGround(@PathVariable Long groundId) {
        return ResponseEntity.ok(ApiResponse.success("Slots fetched", slotService.getSlotsByGround(groundId)));
    }

    @GetMapping("/ground/{groundId}/available")
    public ResponseEntity<ApiResponse<List<Slot>>> getAvailableSlots(
            @PathVariable Long groundId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<Slot> slots = slotService.getAvailableSlotsByGroundAndDate(groundId, date);
        return ResponseEntity.ok(ApiResponse.success("Available slots fetched", slots));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Slot>> getSlotById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Slot fetched", slotService.getSlotById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Slot>> createSlot(@RequestBody Slot slot,
                                                         @RequestParam Long groundId) {
        Ground ground = groundService.getGroundById(groundId);
        slot.setGround(ground);
        Slot created = slotService.createSlot(slot);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Slot created", created));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Slot>> updateSlot(@PathVariable Long id,
                                                         @RequestBody Slot slot) {
        return ResponseEntity.ok(ApiResponse.success("Slot updated", slotService.updateSlot(id, slot)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteSlot(@PathVariable Long id) {
        slotService.deleteSlot(id);
        return ResponseEntity.ok(ApiResponse.success("Slot deleted", null));
    }
}
