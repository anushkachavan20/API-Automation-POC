package com.api.automation.pojo;

public class CreateBookingResponse {

    private int bookingid;
    private BookingData booking;

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public BookingData getBooking() {
        return booking;
    }

    public void setBooking(BookingData booking) {
        this.booking = booking;
    }
}
