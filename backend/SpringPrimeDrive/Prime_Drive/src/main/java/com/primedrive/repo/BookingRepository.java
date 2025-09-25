package com.primedrive.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.primedrive.bean.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Additional query methods can be defined here if needed
}

