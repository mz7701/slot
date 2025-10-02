package com.example.slotgame.controller;

import com.example.slotgame.security.JwtUtil;
import com.example.slotgame.service.SlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/slot")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/play")
    public String play(@RequestHeader("Authorization") String authorization,
                       @RequestParam int bet) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new RuntimeException("인증 토큰이 없습니다");
        }
        String token = authorization.substring(7);
        String username = jwtUtil.getUsername(token);

        return slotService.play(username, bet);
    }
}