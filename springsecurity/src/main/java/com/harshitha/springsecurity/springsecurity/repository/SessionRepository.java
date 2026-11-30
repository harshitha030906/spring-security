package com.harshitha.springsecurity.springsecurity.repository;

import com.harshitha.springsecurity.springsecurity.entities.Session;
import com.harshitha.springsecurity.springsecurity.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface SessionRepository extends JpaRepository<Session,Integer> {
    List<Session> findByUser(User user);

    Optional<Session> findByRefreshToken(String refreshToken);
}
