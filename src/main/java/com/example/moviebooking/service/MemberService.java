package com.example.moviebooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.moviebooking.entity.Member;
import com.example.moviebooking.repository.MemberRepository;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public Member addMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    public Member updateMember(Long id, Member member) {
        Member existingMember = memberRepository.findById(id).orElse(null);

        if (existingMember != null) {
            existingMember.setName(member.getName());
            existingMember.setEmail(member.getEmail());
            existingMember.setCity(member.getCity());
            existingMember.setPassword(member.getPassword());
            return memberRepository.save(existingMember);
        }

        return null;
    }

    public String deleteMember(Long id) {
        if (memberRepository.existsById(id)) {
            memberRepository.deleteById(id);
            return "Member with ID " + id + " deleted successfully.";
        } else {
            return "Member with ID " + id + " not found.";
        }
    }

    
}
