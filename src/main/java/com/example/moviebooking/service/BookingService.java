package com.example.moviebooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.moviebooking.entity.Booking;
import com.example.moviebooking.entity.Member;
import com.example.moviebooking.entity.Movie;
import com.example.moviebooking.repository.BookingRespository;
import com.example.moviebooking.repository.MemberRepository;
import com.example.moviebooking.repository.MovieRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRespository bookingRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private MovieRepository movieRepository;

    public Booking addBooking(Long memberId, Long movieId, Booking booking) {
        Member member = memberRepository.findById(memberId).orElse(null);
        Movie movie = movieRepository.findById(movieId).orElse(null);

        if (member != null && movie != null) {

            booking.setMember(member);
            booking.setMovie(movie);

            double totalAmount = booking.getNoOfSeats() * movie.getTicketPrice();

            if (totalAmount > 1000) {
                totalAmount = totalAmount - (totalAmount * 0.10);
            }

            booking.setTotalAmount(totalAmount);
            booking.setBookingStatus("BOOKED");

            return bookingRepository.save(booking);
        }

        return null;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<Booking> getBookingsByMemberId(Long memberId) {
    return bookingRepository.findByMemberMemberId(memberId);
}

    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setBookingStatus("CANCELLED");
            return bookingRepository.save(booking);
        }
        return null;
    }
   
}
