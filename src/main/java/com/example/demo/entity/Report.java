package com.example.demo.entity;
import jakarta.persistence.*;

@Entity
@Table(name="reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String name;
    private String email;
    private String phone;
    private String type;
    private String customIssue;
    private String description;
    private String status;
    private String createdAt;

    private int userId;

    public Report() {}

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public String getCustomIssue() { return customIssue; }

    public void setCustomIssue(String customIssue) { this.customIssue = customIssue; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getCreatedAt() { return createdAt; }

    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public int getUserId() { return userId; }

    public void setUserId(int userId) { this.userId = userId; }
}
