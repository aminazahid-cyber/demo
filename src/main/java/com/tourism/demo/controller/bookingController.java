package com.tourism.demo.controller;

import com.tourism.demo.dbconnection.dbconnection;
import com.tourism.demo.model.booking;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin(origins = "*")
public class bookingController {

    private booking mapRow(ResultSet rs) throws SQLException {
        booking b = new booking();
        b.setBookingid(rs.getInt("bookingid"));
        b.setPlaceid(rs.getInt("placeid"));
        b.setHotel_id(rs.getInt("hotel_id"));
        b.setBooking_date(rs.getDate("booking_date").toLocalDate());
        b.setUserid(rs.getInt("userid"));
        b.setNo_of_persons(rs.getInt("no_of_persons"));
        b.setTotal_price(rs.getDouble("total_price"));
        b.setStatus(rs.getString("status"));
        b.setTransport_id(rs.getInt("transport_id"));
        b.setNu_of_nights(rs.getInt("nu_of_nights"));
        b.setWith_guide(rs.getBoolean("with_guide"));
        return b;
    }

    @PostMapping("/add")
    public boolean add_booking(@RequestBody booking b) {
        String query = "INSERT INTO booking(userid, placeid, booking_date, travel_date, " +
                "no_of_persons, total_price, status, hotel_id, transport_id, " +
                "nu_of_nights, with_guide) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, b.getUserid());
            ps.setInt(2, b.getPlaceid());
            ps.setDate(3, Date.valueOf(b.getBooking_date()));
            ps.setDate(4, Date.valueOf(b.getTravel_date()));
            ps.setInt(5, b.getNo_of_persons());
            ps.setDouble(6, b.getTotal_price());
            ps.setString(7, b.getStatus());
            ps.setInt(8, b.getHotel_id());
            ps.setInt(9, b.getTransport_id());
            ps.setInt(10, b.getNu_of_nights());
            ps.setBoolean(11, b.isWith_guide());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/all")
    public List<booking> get_all_bookings() {
        List<booking> list = new ArrayList<>();
        String query = "SELECT * FROM booking";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/{id}")
    public booking get_by_id(@PathVariable int id) {
        String query = "SELECT * FROM booking WHERE bookingid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    @GetMapping("/user/{userid}")
    public List<booking> get_bookings_by_user(@PathVariable int userid) {
        List<booking> list = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE userid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, userid);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @PutMapping("/status/{id}")
    public boolean update_status(@PathVariable int id, @RequestParam String status) {
        String query = "UPDATE booking SET status = ? WHERE bookingid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @PutMapping("/cancel/{id}")
    public boolean cancel_booking(@PathVariable int id) {
        return update_status(id, "cancelled");
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete_booking(@PathVariable int id) {
        String query = "DELETE FROM booking WHERE bookingid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/status/{status}")
    public List<booking> get_bookings_by_status(@PathVariable String status) {
        List<booking> list = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE status = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/date/{travel_date}")
    public List<booking> get_bookings_by_travel_date(@PathVariable String travel_date) {
        List<booking> list = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE travel_date = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDate(1, Date.valueOf(LocalDate.parse(travel_date)));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }
}
