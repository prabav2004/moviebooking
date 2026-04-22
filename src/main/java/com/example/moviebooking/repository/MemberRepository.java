package com.example.moviebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.moviebooking.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

}
