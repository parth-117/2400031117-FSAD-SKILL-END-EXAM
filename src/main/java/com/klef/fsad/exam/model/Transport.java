package com.klef.fsad.exam.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Transport 
{
    @Id
    private Long transportId;   // Manual ID (no @GeneratedValue)

    private String name;
    private Date date;
    private String status;

    // Constructors
    public Transport() {}

    public Transport(Long transportId, String name, Date date, String status) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    // Getters & Setters
    public Long getTransportId() { return transportId; }
    public void setTransportId(Long transportId) { this.transportId = transportId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}