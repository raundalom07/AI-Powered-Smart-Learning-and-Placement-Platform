package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.Notification;
import com.smartlearning.backend.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserOrderByCreatedAtDesc(User user);

    Page<Notification> findByUserOrderByCreatedAtDesc(
            User user,
            Pageable pageable
    );

    long countByUserAndIsReadFalse(User user);
}