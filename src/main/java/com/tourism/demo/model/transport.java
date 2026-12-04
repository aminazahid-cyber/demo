package com.tourism.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class transport {
    private  int transport_id;
    private String type;
    private String company;
    private String class_type;
    private String from_city;
    private  String to_city;
    private String departure_time;
    private double price_per_person;
    private int capacity;

    @JsonProperty("available")
    private boolean isAvailable;

    public transport (){

    }

    public transport(int transport_id, String type, String company, String class_type, String from_city, String to_city, double price_per_person, int capacity, boolean isAvailable , String departure_time) {
        this.transport_id = transport_id;
        this.type = type;
        this.company = company;
        this.class_type = class_type;
        this.from_city = from_city;
        this.to_city = to_city;
        this.price_per_person = price_per_person;
        this.capacity = capacity;
        this.isAvailable = isAvailable;
        this.departure_time = departure_time;
    }

    public String getDeparture_time() {
        return departure_time;
    }

    public void setDeparture_time(String departure_time) {
        this.departure_time = departure_time;
    }

    public String getFrom_city() {
        return from_city;
    }

    public void setFrom_city(String from_city) {
        this.from_city = from_city;
    }

    public String getTo_city() {
        return to_city;
    }

    public void setTo_city(String to_city) {
        this.to_city = to_city;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getTransport_id() {
        return transport_id;
    }

    public void setTransport_id(int transport_id) {
        this.transport_id = transport_id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getClass_type() {
        return class_type;
    }

    public void setClass_type(String class_type) {
        this.class_type = class_type;
    }

    public double getPrice_per_person() {
        return price_per_person;
    }

    public void setPrice_per_person(double price_per_person) {
        this.price_per_person = price_per_person;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "transport{" +
                "transport_id=" + transport_id +
                ", type='" + type + '\'' +
                ", company='" + company + '\'' +
                ", class_type='" + class_type + '\'' +
                ", from_city='" + from_city + '\'' +
                ", to_city='" + to_city + '\'' +
                ", departure_time='" + departure_time + '\'' +
                ", price_per_person=" + price_per_person +
                ", capacity=" + capacity +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
