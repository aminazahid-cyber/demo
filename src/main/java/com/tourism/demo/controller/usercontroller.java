package com.tourism.demo.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.tourism.demo.model.user;
import com.tourism.demo.dbconnection.dbconnection;
import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class usercontroller {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody login loginRequest) {
        user loggedInUser = loginuser(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if (loggedInUser != null) {
            return ResponseEntity.ok(
                    java.util.Map.of(
                            "success", true,
                            "message", "Login successful",
                            "user", loggedInUser
                    )
            );
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(java.util.Map.of(
                        "success", false,
                        "message", "Invalid email or password"
                ));
    }

    @PostMapping("/register")
    public boolean register(@RequestBody user registerRequest) {
        return registeruser(registerRequest.getName(), registerRequest.getEmail(), registerRequest.getPassword(), "user");
    }

    public boolean registeruser(String name, String email, String password, String role) {
        if (emailexist(email)) {
            System.out.println("Email already registered!");
            return false;
        }
        String query = "INSERT INTO user (name, email, password, role) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, name);
            smt.setString(2, email);
            smt.setString(3, password);
            smt.setString(4, role);
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
        return false;
    }


    public user loginuser(String email, String password) {
        System.out.println("Trying login with email: " + email + " password: " + password);
        String query = "SELECT * FROM user WHERE email = ? AND password = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, email);
            smt.setString(2, password);
            ResultSet rs = smt.executeQuery();
            if (rs.next()) {
                System.out.println("Login SUCCESS!");
                user u = new user();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                return u;
            } else {
                System.out.println("Login FAILED - no match found!");
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }

    public boolean emailexist(String email) {
        String query = "SELECT * FROM user WHERE email = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, email);
            ResultSet rs = smt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean update_user(String name, String email, int id) {
        String query = "UPDATE user SET name = ?, email = ? WHERE id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setString(1, name);
            smt.setString(2, email);
            smt.setInt(3, id);
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
        return false;
    }

    public boolean change_password(int id, String old_password, String new_password) {
        String check_query = "SELECT * FROM user WHERE id = ? AND password = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement check_smt = conn.prepareStatement(check_query);
            check_smt.setInt(1, id);
            check_smt.setString(2, old_password);
            ResultSet rs = check_smt.executeQuery();
            if (rs.next()) {
                String update_query = "UPDATE user SET password = ? WHERE id = ?";
                PreparedStatement update_smt = conn.prepareStatement(update_query);
                update_smt.setString(1, new_password);
                update_smt.setInt(2, id);
                update_smt.executeUpdate();
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public boolean delete_user(int id) {
        String query = "DELETE FROM user WHERE id = ?";
        try {
            Connection conn = dbconnection.getConnection();
            PreparedStatement smt = conn.prepareStatement(query);
            smt.setInt(1, id);
            return smt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
        return false;
    }

}