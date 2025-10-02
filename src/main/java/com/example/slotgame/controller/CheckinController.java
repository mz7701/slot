package com.example.slotgame.controller;

import com.example.slotgame.service.CheckinService;
import com.example.slotgame.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkin")
public class CheckinController {

    @Autowired
    private CheckinService checkinService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public String checkin(@RequestHeader("Authorization") String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new RuntimeException("인증 토큰이 없습니다");
        }
        String token = authorization.substring(7);
        String username = jwtUtil.getUsername(token);
        return checkinService.checkin(username);
    }
}