package com.hotel.reservation.model;

public class Client {
    private Long id;
    private String email;
    public Client(Long id, String email) { this.id = id; this.email = email; }
    public String getEmail() { return email; }
}
