package com.example.cricket.repository;

import com.example.cricket.entity.Ground;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroundRepository extends JpaRepository<Ground, Long> {
    List<Ground> findByAvailableTrue();
    List<Ground> findByLocationContainingIgnoreCase(String location);
}
