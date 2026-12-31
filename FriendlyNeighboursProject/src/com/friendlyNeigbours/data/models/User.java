package com.friendlyNeigbours.data.models;

public class User {

    private int id;
    private String fullName;
    private String phoneNumber;
    private String roomNumber;
    private UserRole role;

    public User(int id, String fullName, String phoneNumber, String roomNumber, UserRole role) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.roomNumber = roomNumber;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public UserRole getRole() {
        return role;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void login() {
    }

    public void logout() {

    }
}
