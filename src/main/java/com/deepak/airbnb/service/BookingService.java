package com.deepak.airbnb.service;

import com.deepak.airbnb.dto.BookingDto;
import com.deepak.airbnb.dto.BookingRequest;
import com.deepak.airbnb.dto.GuestDto;
import com.deepak.airbnb.dto.HotelReportDto;
import com.stripe.exception.EventDataObjectDeserializationException;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {


    BookingDto initializeBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event) throws EventDataObjectDeserializationException;

    void cancelBooking(Long booking);

    String getBookingStatus(Long booking);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}
