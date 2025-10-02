package com.example.slotgame.service;

import com.example.slotgame.entity.User;
import com.example.slotgame.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankingService {

    @Autowired
    private UserRepository userRepository;

    // 상위 N명 랭킹 조회
    public List<User> getTopUsers(int limit) {
        return userRepository.findTopUsers(limit);
    }
}