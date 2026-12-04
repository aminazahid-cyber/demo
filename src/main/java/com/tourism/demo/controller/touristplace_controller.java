package com.tourism.demo.controller;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import com.tourism.demo.dbconnection.dbconnection;
import com.tourism.demo.model.touristplace;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/touristplace")
@CrossOrigin(origins = "*")
public class touristplace_controller {

    public touristplace mapRow(ResultSet rs) throws SQLException {
        touristplace tp = new touristplace();
        tp.setplace_id(rs.getInt("place_id"));
        tp.setName(rs.getString("name"));
        tp.setCity(rs.getString("city"));
        tp.setTicketprice(rs.getDouble("ticketprice"));
        tp.setRatings(rs.getDouble("ratings"));
        tp.setDescription(rs.getString("description"));
        tp.setCategory(rs.getString("category"));
        tp.setBestSeason(rs.getString("bestSeason"));
        tp.setAvailable(rs.getBoolean("isAvailable"));
        tp.setImageUrl(rs.getString("imageUrl"));
        return tp;
    }

    @PostMapping("/add")
    public boolean add_touristplace(@RequestBody touristplace tp) {
        String query = "INSERT INTO touristplace(name, city, ticketprice, ratings, " +
                "description, category, bestSeason, isAvailable, imageUrl) " +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, tp.getName());
            smt.setString(2, tp.getCity());
            smt.setDouble(3, tp.getTicketprice());
            smt.setDouble(4, tp.getRatings());
            smt.setString(5, tp.getDescription());
            smt.setString(6, tp.getCategory());
            smt.setString(7, tp.getBestSeason());
            smt.setBoolean(8, tp.getisAvailable());
            smt.setString(9, tp.getImageUrl());
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding tourist place: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/all")
    public List<touristplace> get_all_touristplace() {
        List<touristplace> list = new ArrayList<>();
        String query = "SELECT * FROM touristplace";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error fetching places: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/{id}")
    public touristplace get_by_id(@PathVariable int id) {
        String query = "SELECT * FROM touristplace WHERE place_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.out.println("Error fetching place by ID: " + e.getMessage());
        }
        return null;
    }

    @PutMapping("/edit/{id}")

    public boolean update_touristplace(@PathVariable Integer id, @RequestBody touristplace tp) {
        System.out.println("Received Object: " + tp.getName());
        // If this line does not print in your terminal, the 400 error is happening BEFORE it hits your code.
        // ...

        String query = "UPDATE touristplace SET name=?, city=?, ticketprice=?, ratings=?, " +
                "description=?, category=?, bestSeason=?, isAvailable=?, imageUrl=? " +
                "WHERE place_id=?";

        try {
            System.out.println("UPDATE called | ID: " + id + " | name: " + tp.getName() + " | available: " + tp.getisAvailable());
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);

            smt.setString(1, tp.getName());
            smt.setString(2, tp.getCity());
            smt.setDouble(3, tp.getTicketprice() != null ? tp.getTicketprice() : 0.0);
            smt.setDouble(4, tp.getRatings() != null ? tp.getRatings() : 0.0);

            smt.setString(5, tp.getDescription());
            smt.setString(6, tp.getCategory());
            smt.setString(7, tp.getBestSeason());
            // Inside update_touristplace method
// Add this check to prevent saving nulls if the value wasn't mapped
            Boolean isAvailable = tp.getisAvailable();
            smt.setBoolean(8, (isAvailable != null) ? isAvailable : false);
            smt.setString(9, tp.getImageUrl());

            // IMPORTANT: use id from URL, not tp.getplace_id()
            // In update_touristplace method

            smt.setInt(10, id);// Use setInt for the ID

            System.out.println("--- VALUES BEING SET ---");
            System.out.println("1. name: " + tp.getName());
            System.out.println("2. city: " + tp.getCity());
            System.out.println("3. ticketprice: " + tp.getTicketprice());
            System.out.println("4. ratings: " + tp.getRatings());
            System.out.println("5. description: " + tp.getDescription());
            System.out.println("6. category: " + tp.getCategory());
            System.out.println("7. bestSeason: " + tp.getBestSeason());
            System.out.println("8. isAvailable: " + tp.getisAvailable());
            System.out.println("9. imageUrl: " + tp.getImageUrl());
            System.out.println("10. id: " + id);
            System.out.println("------------------------");

            int rows = smt.executeUpdate();



            if (rows > 0) {
                return true;
            }

            // If user saved the same values, MySQL may return 0 rows changed.
            PreparedStatement check = conn.prepareStatement(
                    "SELECT COUNT(*) FROM touristplace WHERE place_id=?"
            );
            check.setInt(1, id);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating place: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }
    @PostMapping("/upload")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            // Save to your project's image folder
            String uploadDir = "src/main/resources/static/images/";
            String filename = file.getOriginalFilename();
            Path path = Paths.get(uploadDir + filename);
            Files.write(path, file.getBytes());

            return Map.of("filename", filename);
        } catch (Exception e) {
            return Map.of("error", e.getMessage());
        }
    }
    @DeleteMapping("/delete/{id}")
    public boolean delete_touristplace(@PathVariable int id) {
        String query = "DELETE FROM touristplace WHERE place_id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting place: " + e.getMessage());
        }
        return false;
    }

    @GetMapping("/city/{city}")
    public List<touristplace> search_by_city(@PathVariable String city) {
        List<touristplace> list = new ArrayList<>();
        String query = "SELECT * FROM touristplace WHERE city = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, city);
            ResultSet rs = smt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error searching by city: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/category/{category}")
    public List<touristplace> search_by_category(@PathVariable String category) {
        List<touristplace> list = new ArrayList<>();
        String query = "SELECT * FROM touristplace WHERE category = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error searching by category: " + e.getMessage());
        }
        return list;
    }

    @GetMapping("/rating/{min_rating}")
    public List<touristplace> search_by_min_rating(@PathVariable double min_rating) {
        List<touristplace> list = new ArrayList<>();
        String query = "SELECT * FROM touristplace WHERE ratings >= ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setDouble(1, min_rating);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println("Error filtering by rating: " + e.getMessage());
        }
        return list;
    }
}