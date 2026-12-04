package com.tourism.demo.controller;

import com.tourism.demo.dbconnection.dbconnection;
import com.tourism.demo.model.review;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/review")
@CrossOrigin(origins = "*")
public class reviewController {

    public review mapRow(ResultSet rs) throws SQLException {
        review r = new review();
        r.setReviewid(rs.getInt("reviewid"));
        r.setPlaceid(rs.getInt("placeid"));
        r.setUserid(rs.getInt("user_id"));
        r.setRating(rs.getDouble("rating"));
        r.setComment(rs.getString("comment"));
        r.setReviewdate(rs.getDate("reviewdate").toLocalDate());
        return r;
    }

    @PostMapping("/add")
    public boolean add_review(@RequestBody review r) {
        String query = "INSERT INTO review(placeid, user_id, rating, comment, reviewdate) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setInt(1, r.getPlaceid());
            smt.setInt(2, r.getUserid());
            smt.setDouble(3, r.getRating());
            smt.setString(4, r.getComment());
            smt.setDate(5, Date.valueOf(r.getReviewdate()));
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/all")
    public List<review> get_all_reviews() {
        List<review> list = new ArrayList<>();
        String query = "SELECT * FROM review";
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
    public review get_by_id(@PathVariable int id) {
        String query = "SELECT * FROM review WHERE reviewid = ?";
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

    @GetMapping("/place/{placeid}")
    public List<review> get_reviews_by_place(@PathVariable int placeid) {
        List<review> list = new ArrayList<>();
        String query = "SELECT * FROM review WHERE placeid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, placeid);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/user/{userid}")
    public List<review> get_reviews_by_user(@PathVariable int userid) {
        List<review> list = new ArrayList<>();
        String query = "SELECT * FROM review WHERE user_id = ?";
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

    @GetMapping("/average/{placeid}")
    public double get_average_rating(@PathVariable int placeid) {
        String query = "SELECT AVG(rating) as avg_rating FROM review WHERE placeid = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, placeid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble("avg_rating");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return 0.0;
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete_review(@PathVariable int id) {
        String query = "DELETE FROM review WHERE reviewid = ?";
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

    @PutMapping("/update")
    public boolean update_review(@RequestBody review r) {
        String query = "UPDATE review SET rating=?, comment=?, reviewdate=? WHERE reviewid=?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDouble(1, r.getRating());
            ps.setString(2, r.getComment());
            ps.setDate(3, Date.valueOf(r.getReviewdate()));
            ps.setInt(4, r.getReviewid());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return false;
    }
}
