package com.example.slotgame.service;

import com.example.slotgame.entity.User;
import com.example.slotgame.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CheckinService {

    @Autowired
    private UserRepository userRepository;

    public String checkin(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다"));

        LocalDate today = LocalDate.now();

        if (user.getLastCheckin() != null && user.getLastCheckin().isEqual(today)) {
            return "이미 오늘 출석했습니다!";
        }

        user.setLastCheckin(today);
        user.setBalance(user.getBalance() + 10000);
        userRepository.save(user);

        return "출석 완료! 10,000원이 지급되었습니다.";
    }
}