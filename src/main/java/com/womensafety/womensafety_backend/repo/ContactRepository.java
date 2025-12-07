package com.womensafety.womensafety_backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.womensafety.womensafety_backend.model.Contact;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findByUserId(Long userId);
}
