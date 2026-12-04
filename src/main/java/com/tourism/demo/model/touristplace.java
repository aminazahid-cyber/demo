package com.tourism.demo.model;
import com.fasterxml.jackson.annotation.JsonProperty;

public class touristplace {

    @JsonProperty("place_id")
    private Integer place_id;

    private String name;
    private  String city;
    private Double ticketprice;
    private  Double ratings;

    @JsonProperty("description")
    private  String  description;

    @JsonProperty("category")
    private String category;
    private String bestSeason;

    @JsonProperty("isAvailable")
    private Boolean isAvailable;
    private String imageUrl;

     public touristplace(){

     }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public touristplace(Integer id, String name, String city, Double ticketprice, Double ratings, String description, String category, String bestSeason, Boolean isAvailable, String imageUrl) {
        this.place_id = id;
        this.name = name;
        this.city = city;
        this.ticketprice = ticketprice;
        this.ratings = ratings;
        this.description = description;
        this.category = category;
        this.bestSeason = bestSeason;
        this.isAvailable = isAvailable;
        this.imageUrl = imageUrl;
    }

    public String getBestSeason() {
        return bestSeason;
    }

    public void setBestSeason(String bestSeason) {
        this.bestSeason = bestSeason;
    }


    public Boolean getisAvailable() {
        return isAvailable;
    }


    public void setAvailable(Boolean available) {
        isAvailable = available;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @JsonProperty("place_id")
    public Integer getplace_id() {
        return place_id;
    }

    @JsonProperty("place_id")
    public void setplace_id(Integer id) {
        this.place_id = id;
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

    public Double getTicketprice() {
        return ticketprice;
    }

    public void setTicketprice(Double ticketprice) {
        this.ticketprice = ticketprice;
    }

    public Double getRatings() {
        return ratings;
    }

    public void setRatings(Double ratings) {
        this.ratings = ratings;
    }

    @Override
    public String toString() {
        return "touristplace{" +
                "id=" + place_id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", ticketprice=" + ticketprice +
                ", ratings=" + ratings +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", bestSeason='" + bestSeason + '\'' +
                ", isAvailable=" + isAvailable +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
