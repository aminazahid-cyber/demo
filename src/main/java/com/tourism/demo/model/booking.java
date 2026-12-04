package com.tourism.demo.model;
import java.time.LocalDate;
import java.time.LocalTime;
public class booking{
    private Integer bookingid;
    private Integer userid;
    private Integer placeid;
    private LocalDate booking_date;
    private LocalDate travel_date;
    private Integer no_of_persons;
    private Double total_price;
    private String status;
    private Integer hotel_id;
    private Integer transport_id;
    private Integer nu_of_nights;
    private Boolean with_guide;

    public booking(){

    }


    public booking(Integer bookingid, Integer userid, Integer placeid, LocalDate booking_date, LocalDate travel_date, Integer no_of_persons, Double total_price, String status, Integer hotel_id, Integer nu_of_nights, Boolean with_guide, Integer transport_id ) {
        this.bookingid = bookingid;
        this.userid = userid;
        this.placeid = placeid;
        this.booking_date = booking_date;
        this.travel_date = travel_date;
        this.no_of_persons = no_of_persons;
        this.total_price = total_price;
        this.status = status;
        this.hotel_id = hotel_id;
        this.nu_of_nights = nu_of_nights;
        this.with_guide = with_guide;
        this.transport_id = transport_id;
    }

    public Integer getTransport_id() {
        return transport_id;
    }

    public void setTransport_id(Integer transport_id) {
        this.transport_id = transport_id;
    }

    public Integer getBookingid() {
        return bookingid;
    }

    public void setBookingid(Integer bookingid) {
        this.bookingid = bookingid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getHotel_id() {
        return hotel_id;
    }

    public void setHotel_id(Integer hotel_id) {
        this.hotel_id = hotel_id;
    }

    public Integer getNu_of_nights() {
        return nu_of_nights;
    }

    public void setNu_of_nights(Integer nu_of_nights) {
        this.nu_of_nights = nu_of_nights;
    }

    public Boolean isWith_guide() {
        return with_guide;
    }

    public void setWith_guide(Boolean with_guide) {
        this.with_guide = with_guide;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public Integer getPlaceid() {
        return placeid;
    }

    public void setPlaceid(Integer placeid) {
        this.placeid = placeid;
    }

    public LocalDate getBooking_date() {
        return booking_date;
    }

    public void setBooking_date(LocalDate booking_date) {
        this.booking_date = booking_date;
    }

    public LocalDate getTravel_date() {
        return travel_date;
    }

    public void setTravel_date(LocalDate travel_date) {
        this.travel_date = travel_date;
    }

    public Integer getNo_of_persons() {
        return no_of_persons;
    }

    public void setNo_of_persons(Integer no_of_persons) {
        this.no_of_persons = no_of_persons;
    }

    public Double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(Double total_price) {
        this.total_price = total_price;
    }

    @Override
    public String toString() {
        return "booking{" +
                "bookingid=" + bookingid +
                ", userid=" + userid +
                ", placeid=" + placeid +
                ", booking_date=" + booking_date +
                ", travel_date=" + travel_date +
                ", no_of_persons=" + no_of_persons +
                ", total_price=" + total_price +
                ", status='" + status + '\'' +
                ", hotel_id=" + hotel_id +
                ", transport_id=" + transport_id +
                ", nu_of_nights=" + nu_of_nights +
                ", with_guide=" + with_guide +
                '}';
    }
}