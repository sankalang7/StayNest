package com.sankalang.project.StayNest.dto;

import com.sankalang.project.StayNest.entity.HotelContactInfo;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
public class HotelDto {

    private Long id;

    private String name;

    private String city;

    private String[] photos;

    private String[] amenities;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private HotelContactInfo contactInfo;

    private Boolean active;
}
