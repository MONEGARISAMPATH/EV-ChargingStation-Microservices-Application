package com.example.demo.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Slot;
@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByStationIdAndDateOrderByStartTimeAsc(Long stationId, LocalDate date);
    boolean existsByStationIdAndDateAndStartTime(Long stationId, LocalDate date, LocalTime startTime);
    long countByStationIdAndDateAndBookedFalse(Long stationId, LocalDate date);
}
