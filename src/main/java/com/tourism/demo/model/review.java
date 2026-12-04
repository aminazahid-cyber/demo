package com.tourism.demo.model;

import java.time.LocalDate;

public class review {
    private int reviewid;
    private int user_id;
    private Integer placeid;
    private double rating;
    private String  comment;
    private LocalDate reviewdate;

     public review(){

     }

    public review(int reviewid, int userid, int placeid, double rating, String cooment, LocalDate reviewdate) {
        this.reviewid = reviewid;
        this.user_id = userid;
        this.placeid = placeid;
        this.rating = rating;
        this.comment = cooment;
        this.reviewdate = reviewdate;
    }

    public int getReviewid() {
        return reviewid;
    }

    public void setReviewid(int reviewid) {
        this.reviewid = reviewid;
    }

    public int getUserid() {
        return user_id;
    }

    public void setUserid(int userid) {
        this.user_id = userid;
    }

    public int getPlaceid() {
        return placeid;
    }

    public void setPlaceid(int placeid) {
        this.placeid = placeid;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String cooment) {
        this.comment = cooment;
    }

    public LocalDate getReviewdate() {
        return reviewdate;
    }

    public void setReviewdate(LocalDate reviewdate) {
        this.reviewdate = reviewdate;
    }


    @Override
    public String toString() {
        return "review{" +
                "reviewid=" + reviewid +
                ", userid=" + user_id +
                ", placeid=" + placeid +
                ", rating=" + rating +
                ", cooment='" + comment + '\'' +
                ", reviewdate='" + reviewdate + '\'' +
                '}';
    }
}
