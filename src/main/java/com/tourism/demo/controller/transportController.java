package com.tourism.demo.controller;

import com.tourism.demo.model.transport;
import com.tourism.demo.dbconnection.dbconnection;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/transport")
@CrossOrigin(origins = "*")
public class transportController {

    private transport mapRow(ResultSet rs) throws SQLException {
        transport t = new transport();
        t.setTransport_id(rs.getInt("transport_id"));
        t.setType(rs.getString("type"));
        t.setCompany(rs.getString("company"));
        t.setClass_type(rs.getString("class_type"));
        t.setFrom_city(rs.getString("from_city"));
        t.setTo_city(rs.getString("to_city"));
        t.setDeparture_time(rs.getString("departure_time"));
        t.setPrice_per_person(rs.getDouble("price_per_person"));
        t.setCapacity(rs.getInt("capacity"));
        t.setAvailable(rs.getBoolean("isAvailable"));
        return t;
    }

    @PostMapping("/add")
    public boolean add_transport(@RequestBody transport t) {
        String query = "INSERT INTO transport(type, company, class_type, from_city, to_city, " +
                "departure_time, price_per_person, capacity, isAvailable) " +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, t.getType());
            ps.setString(2, t.getCompany());
            ps.setString(3, t.getClass_type());
            ps.setString(4, t.getFrom_city());
            ps.setString(5, t.getTo_city());
            ps.setString(6, t.getDeparture_time());
            ps.setDouble(7, t.getPrice_per_person());
            ps.setInt(8, t.getCapacity());
            ps.setBoolean(9, t.isAvailable());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding transport: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/all")
    public List<transport> get_all_transports() {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching transports: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/{id}")
    public transport get_by_id(@PathVariable int id) {
        String query = "SELECT * FROM transport WHERE transport_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.out.println("Error fetching transport by ID: " + e.getMessage());
        }
        return null;
    }

    @PutMapping("/update")
    public boolean update_transport(@RequestBody transport t) {
        String query = "UPDATE transport SET type=?, company=?, class_type=?, from_city=?, " +
                "to_city=?, departure_time=?, price_per_person=?, capacity=?, " +
                "isAvailable=? WHERE transport_id=?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, t.getType());
            ps.setString(2, t.getCompany());
            ps.setString(3, t.getClass_type());
            ps.setString(4, t.getFrom_city());
            ps.setString(5, t.getTo_city());
            ps.setString(6, t.getDeparture_time());
            ps.setDouble(7, t.getPrice_per_person());
            ps.setInt(8, t.getCapacity());
            ps.setBoolean(9, t.isAvailable());
            ps.setInt(10, t.getTransport_id());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating transport: " + e.getMessage());
        }
        return false;
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete_transport(@PathVariable int id) {
        String query = "DELETE FROM transport WHERE transport_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting transport: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/route")
    public List<transport> search_by_route(@RequestParam String from, @RequestParam String to) {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport WHERE from_city = ? AND to_city = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, from);
            ps.setString(2, to);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error searching by route: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/type/{type}")
    public List<transport> search_by_type(@PathVariable String type) {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport WHERE type = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error searching by type: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/price/{max_price}")
    public List<transport> filter_by_max_price(@PathVariable double max_price) {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport WHERE price_per_person <= ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDouble(1, max_price);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error filtering by price: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/available")
    public List<transport> get_available_transports() {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport WHERE isAvailable = true";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching available transports: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/class/{class_type}")
    public List<transport> search_by_class(@PathVariable String class_type) {
        List<transport> list = new ArrayList<>();
        String query = "SELECT * FROM transport WHERE class_type = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, class_type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error searching by class: " + e.getMessage());
        }
        return list;
    }
}