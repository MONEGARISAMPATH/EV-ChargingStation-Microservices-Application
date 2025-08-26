package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.RegisteredStation;

@Repository
public interface RegisteredStationRepository  extends JpaRepository<RegisteredStation, Long> {
    List<RegisteredStation> findByPincode(String pincode);
}
