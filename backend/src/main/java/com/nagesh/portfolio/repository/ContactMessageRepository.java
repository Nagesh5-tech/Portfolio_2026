package com.nagesh.portfolio.repository;

import com.nagesh.portfolio.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for persisting and querying {@link ContactMessage} entries in MySQL.
 */
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    List<ContactMessage> findAllByOrderByCreatedAtDesc();
}
