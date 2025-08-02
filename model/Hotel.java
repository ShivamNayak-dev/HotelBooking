package com.example.hotelbooking.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hotels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hotel {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

//@Column(nullable = false)
@Column(name="name")
private String name;

//@Column(nullable = false)
@Column(name="location")
private String location;

@Column(name="availableRoom")
private int availableRoom;

@Column(name="pricePerNight")
private double pricePerNight;
	
}
