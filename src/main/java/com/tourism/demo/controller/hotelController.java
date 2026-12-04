package com.tourism.demo.controller;

import com.tourism.demo.dbconnection.dbconnection;
import com.tourism.demo.model.hotel;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/hotel")
@CrossOrigin(origins = "*")
public class hotelController {

    private hotel mapRow(ResultSet rs) throws SQLException {
        hotel ho = new hotel();
        ho.setHotel_id(rs.getInt("hotel_id"));
        ho.setName(rs.getString("name"));
        ho.setCity(rs.getString("city"));
        ho.setLocation(rs.getString("location"));
        ho.setPrice_per_night(rs.getDouble("price_per_night"));
        ho.setRoom_type(rs.getString("room_type"));
        ho.settotal_Rooms(rs.getInt("total_rooms"));
        ho.setAvailable(rs.getBoolean("isAvailable"));
        ho.setRatings(rs.getDouble("ratings"));
        ho.setStars(rs.getInt("stars"));
        return ho;
    }

    @PostMapping("/add")
    public boolean add_hotel(@RequestBody hotel h) {
        String query = "INSERT INTO hotel(name, city, location, price_per_night, room_type, total_rooms, isAvailable, ratings, stars) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, h.getName());
            smt.setString(2, h.getCity());
            smt.setString(3, h.getLocation());
            smt.setDouble(4, h.getPrice_per_night());
            smt.setString(5, h.getRoom_type());
            smt.setInt(6, h.gettotal_Rooms());
            smt.setBoolean(7, h.isAvailable());
            smt.setDouble(8, h.getRatings());
            smt.setInt(9, h.getStars());
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/all")
    public List<hotel> get_all_hotel() {
        List<hotel> list = new ArrayList<>();
        String query = "SELECT * FROM hotel";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/{id}")
    public hotel get_by_id(@PathVariable int id) {
        String query = "SELECT * FROM hotel WHERE hotel_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setInt(1, id);
            ResultSet rs = smt.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    @PutMapping("/update")
    public boolean update_hotel(@RequestBody hotel ho) {
        String query = "UPDATE hotel SET name=?, city=?, location=?, stars=?, price_per_night=?, room_type=?, isAvailable=?, ratings=?, total_rooms=? WHERE hotel_id=?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, ho.getName());
            smt.setString(2, ho.getCity());
            smt.setString(3, ho.getLocation());
            smt.setInt(4, ho.getStars());
            smt.setDouble(5, ho.getPrice_per_night());
            smt.setString(6, ho.getRoom_type());
            smt.setBoolean(7, ho.isAvailable());
            smt.setDouble(8, ho.getRatings());
            smt.setInt(9, ho.gettotal_Rooms());
            smt.setInt(10, ho.getHotel_id());
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete_hotel(@PathVariable int id) {
        String query = "DELETE FROM hotel WHERE hotel_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setInt(1, id);
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/city/{city}")
    public List<hotel> search_by_city(@PathVariable String city) {
        List<hotel> list = new ArrayList<>();
        String query = "SELECT * FROM hotel WHERE city = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, city);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/roomtype/{room_type}")
    public List<hotel> search_by_room_type(@PathVariable String room_type) {
        List<hotel> list = new ArrayList<>();
        String query = "SELECT * FROM hotel WHERE room_type = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, room_type);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/stars/{min_stars}")
    public List<hotel> filter_by_stars(@PathVariable int min_stars) {
        List<hotel> list = new ArrayList<>();
        String query = "SELECT * FROM hotel WHERE stars >= ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setInt(1, min_stars);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/available")
    public List<hotel> get_available_hotels() {
        List<hotel> list = new ArrayList<>();
        String query = "SELECT * FROM hotel WHERE isAvailable = true";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }
}
