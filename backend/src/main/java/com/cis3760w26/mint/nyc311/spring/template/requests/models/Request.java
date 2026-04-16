package com.cis3760w26.mint.nyc311.spring.template.requests.models;

//libraries for Entity, Id, and DateTime
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Request {

    @Id
    private Integer id;
    
    private String problemDetail;
    private Float latitude;
    private Float longitude;
    private Integer zipcode;
    private String problemStatus;
    private LocalDateTime createdDate;

    public Request() {

    }

    //constructor
    public Request(Integer id, String problemDetail, Float latitude, Float longitude, Integer zipcode, String problemStatus, LocalDateTime createdDate) {
        this.id = id;
        this.problemDetail = problemDetail;
        this.latitude = latitude;
        this.longitude = longitude;
        this.zipcode = zipcode;
        this.problemStatus = problemStatus;
        this.createdDate = createdDate;
    }

    //getters and setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProblemDetail() {
        return problemDetail;
    }

    public void setProblemDetail(String problemDetail) {
        this.problemDetail = problemDetail;
    }

    public Float getLatitude() {
        return latitude;
    }

    public void setLatitude(Float latitude) {
        this.latitude = latitude;
    }

    public Float getLongitude() {
        return longitude;
    }

    public void setLongitude(Float longitude) {
        this.longitude = longitude;
    }

    public Integer getZipcode() {
        return zipcode;
    }

    public void setZipcode(Integer zipcode) {
        this.zipcode = zipcode;
    }

    public String getProblemStatus() {
        return problemStatus;
    }

    public void setProblemStatus(String problemStatus) {
        this.problemStatus = problemStatus;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
