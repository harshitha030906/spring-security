package com.harshitha.springsecurity.springsecurity.service;

import com.harshitha.springsecurity.springsecurity.entities.Session;
import com.harshitha.springsecurity.springsecurity.entities.User;
import com.harshitha.springsecurity.springsecurity.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final int Session_limit = 2;

    public void generateNewSession(User user, String refreshToken){
        List<Session> sessions = sessionRepository.findByUser(user);

        if(sessions.size() == Session_limit){
            sessions.sort(Comparator.comparing(Session::getLastUsedAt));

            sessionRepository.delete(sessions.getFirst());
        }

        Session newSession = Session.builder().user(user).refreshToken(refreshToken).build();

        sessionRepository.save(newSession);
    }
}
