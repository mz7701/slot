package com.example.slotgame.service;

import com.example.slotgame.entity.User;
import com.example.slotgame.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SlotService {

    @Autowired
    private UserRepository userRepository;

    private final List<String> symbols = Arrays.asList("🍒", "🍋", "⭐", "💎", "🔔");

    public String play(String username, int bet) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다"));

        if (bet <= 0) return "베팅 금액이 올바르지 않습니다.";
        if (user.getBalance() < bet) return "잔액이 부족합니다!";

        // 베팅 차감
        user.setBalance(user.getBalance() - bet);

        // 슬롯 심볼 랜덤 생성
        Random rnd = new Random();
        String s1 = symbols.get(rnd.nextInt(symbols.size()));
        String s2 = symbols.get(rnd.nextInt(symbols.size()));
        String s3 = symbols.get(rnd.nextInt(symbols.size()));

        // 보상 계산 (심볼 조합 기반)
        int multiplier = calculateMultiplier(s1, s2, s3);
        int reward = bet * multiplier;

        user.setBalance(user.getBalance() + reward);
        userRepository.save(user);

        return String.format("결과: %s | %s | %s → 배율: %dx, 보상: %d원, 현재 잔액: %d원",
                s1, s2, s3, multiplier, reward, user.getBalance());
    }

    private int calculateMultiplier(String s1, String s2, String s3) {
        if (s1.equals(s2) && s2.equals(s3)) {
            switch (s1) {
                case "🍒": return 1;
                case "🍋": return 2;
                case "⭐": return 10;
                case "🔔": return 20;
                case "💎": return 200;
            }
        }
        return 0; // 나머지는 꽝
    }
}