package com.example.slotgame.controller;

import com.example.slotgame.entity.User;
import com.example.slotgame.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
public class RankingController {

    @Autowired
    private RankingService rankingService;

    @GetMapping("/top")
    public List<User> getTopUsers(@RequestParam(defaultValue = "10") int limit) {
        return rankingService.getTopUsers(limit);
    }
}