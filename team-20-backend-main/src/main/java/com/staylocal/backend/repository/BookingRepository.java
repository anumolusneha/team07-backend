package com.staylocal.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.staylocal.backend.entity.Booking;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByHostId(Long hostId);
}