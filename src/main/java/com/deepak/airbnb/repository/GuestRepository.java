package com.deepak.airbnb.repository;

import com.deepak.airbnb.entity.Guest;
import com.deepak.airbnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByUser(User user);
}
