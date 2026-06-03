package com.example.cricket.controller;

import com.example.cricket.dto.response.ApiResponse;
import com.example.cricket.entity.Ground;
import com.example.cricket.service.GroundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grounds")
public class GroundController {

    @Autowired
    private GroundService groundService;

    @GetMapping("/public/all")
    public ResponseEntity<ApiResponse<List<Ground>>> getAllGrounds() {
        return ResponseEntity.ok(ApiResponse.success("Grounds fetched", groundService.getAllGrounds()));
    }

    @GetMapping("/public/available")
    public ResponseEntity<ApiResponse<List<Ground>>> getAvailableGrounds() {
        return ResponseEntity.ok(ApiResponse.success("Available grounds fetched", groundService.getAvailableGrounds()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Ground>> getGroundById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Ground fetched", groundService.getGroundById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Ground>> createGround(@RequestBody Ground ground) {
        Ground created = groundService.createGround(ground);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Ground created", created));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Ground>> updateGround(@PathVariable Long id,
                                                             @RequestBody Ground ground) {
        return ResponseEntity.ok(ApiResponse.success("Ground updated", groundService.updateGround(id, ground)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteGround(@PathVariable Long id) {
        groundService.deleteGround(id);
        return ResponseEntity.ok(ApiResponse.success("Ground deleted", null));
    }
}
