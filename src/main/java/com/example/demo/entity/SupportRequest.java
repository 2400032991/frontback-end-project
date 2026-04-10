package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="support_requests")
public class SupportRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String type;
    private String message;
    private String status;

    private int userId;

    public SupportRequest() {}

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public int getUserId() { return userId; }

    public void setUserId(int userId) { this.userId = userId; }
}