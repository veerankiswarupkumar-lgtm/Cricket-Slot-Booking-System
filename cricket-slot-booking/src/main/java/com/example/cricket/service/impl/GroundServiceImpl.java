package com.example.cricket.service.impl;

import com.example.cricket.entity.Ground;
import com.example.cricket.exception.CustomException;
import com.example.cricket.repository.GroundRepository;
import com.example.cricket.service.GroundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroundServiceImpl implements GroundService {

    @Autowired
    private GroundRepository groundRepository;

    @Override
    public Ground createGround(Ground ground) {
        return groundRepository.save(ground);
    }

    @Override
    public Ground getGroundById(Long id) {
        return groundRepository.findById(id)
                .orElseThrow(() -> new CustomException("Ground not found with id: " + id, HttpStatus.NOT_FOUND));
    }

    @Override
    public List<Ground> getAllGrounds() {
        return groundRepository.findAll();
    }

    @Override
    public List<Ground> getAvailableGrounds() {
        return groundRepository.findByAvailableTrue();
    }

    @Override
    public Ground updateGround(Long id, Ground updatedGround) {
        Ground existing = getGroundById(id);
        existing.setName(updatedGround.getName());
        existing.setLocation(updatedGround.getLocation());
        existing.setDescription(updatedGround.getDescription());
        existing.setPricePerSlot(updatedGround.getPricePerSlot());
        existing.setAvailable(updatedGround.isAvailable());
        return groundRepository.save(existing);
    }

    @Override
    public void deleteGround(Long id) {
        getGroundById(id);
        groundRepository.deleteById(id);
    }
}
