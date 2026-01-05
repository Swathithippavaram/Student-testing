package com.db;

public class Student1 {

    private int id;
    private String name;
    private String email;
    private String branch;

    // Constructor
    public Student1(int id, String name, String email, String branch) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.branch = branch;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBranch() {
        return branch;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    // ✅ CORRECT use of @Override (from Object class)
    @Override
    public String toString() {
        return "Student1 [id=" + id +
               ", name=" + name +
               ", email=" + email +
               ", branch=" + branch + "]";
    }
}
