package com.example.hotelbooking.repository;

import com.example.hotelbooking.model.Hotel;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
public interface HotelRepository extends JpaRepository<Hotel, Long> {

	List<Hotel> findByLocation(String location);

	List<Hotel> findAll();

	Optional<Hotel> findById(Long id);

	Hotel save(Hotel hotel);

	void deleteById(Long id);
	
}
