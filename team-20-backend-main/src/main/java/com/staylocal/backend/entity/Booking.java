package com.staylocal.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String userName;

    private Long homestayId;
    private String homestayName;
    private String homestayImage;
    private String location;

    private String startDate;
    private String endDate;
    private Integer guests;
    private Double totalPrice;
    private String status;

    private Long hostId;

    // ✅ REQUIRED SETTER
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}