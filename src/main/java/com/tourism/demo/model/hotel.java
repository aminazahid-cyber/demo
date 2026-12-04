package com.tourism.demo.model;

public class hotel {
    private int hotel_id;
    private String name;
    private  String city;
    private String location;
    private int stars;
    private double price_per_night;
    private String room_type;
    private boolean isAvailable;
    private double ratings;
    private int total_rooms;

    public  hotel(){

    }

    public hotel(int hotel_id, String name, String city, String location, int stars, double price_per_night, String room_type, boolean isAvailable, double ratings, int total_rooms) {
        this.hotel_id = hotel_id;
        this.name = name;
        this.city = city;
        this.location = location;
        this.stars = stars;
        this.price_per_night = price_per_night;
        this.room_type = room_type;
        this.isAvailable = isAvailable;
        this.ratings = ratings;
        this.total_rooms = total_rooms;
    }

    public int getHotel_id() {
        return hotel_id;
    }

    public void setHotel_id(int hotel_id) {
        this.hotel_id = hotel_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public double getPrice_per_night() {
        return price_per_night;
    }

    public void setPrice_per_night(double price_per_night) {
        this.price_per_night = price_per_night;
    }

    public String getRoom_type() {
        return room_type;
    }

    public void setRoom_type(String room_type) {
        this.room_type = room_type;
    }


    public boolean isAvailable() {
        return isAvailable;
    }

    public int getTotal_rooms() {
        return total_rooms;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public int gettotal_Rooms() {
        return total_rooms;
    }

    public void settotal_Rooms(int rooms) {
        this.total_rooms = total_rooms;
    }

    @Override
    public String toString() {
        return "hotel{" +
                "hotel_id=" + hotel_id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", location='" + location + '\'' +
                ", stars=" + stars +
                ", price_per_night=" + price_per_night +
                ", room_type='" + room_type + '\'' +
                ", isAvailable=" + isAvailable +
                ", ratings=" + ratings +
                ", total_rooms=" + total_rooms +
                '}';
    }
}
