package com.example.moviebooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.moviebooking.entity.Booking;

public interface BookingRespository extends JpaRepository<Booking, Long> {

    List<Booking> findByMemberMemberId(Long memberId);
}