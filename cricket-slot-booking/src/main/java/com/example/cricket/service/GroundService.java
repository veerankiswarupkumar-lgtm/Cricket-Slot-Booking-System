package com.example.cricket.service;

import com.example.cricket.entity.Ground;

import java.util.List;

public interface GroundService {
    Ground createGround(Ground ground);
    Ground getGroundById(Long id);
    List<Ground> getAllGrounds();
    List<Ground> getAvailableGrounds();
    Ground updateGround(Long id, Ground ground);
    void deleteGround(Long id);
}
