package com.example.slotgame.repository;

import com.example.slotgame.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    // 잔액 기준 상위 N명
    @Query(value = "SELECT u FROM User u ORDER BY u.balance DESC")
    List<User> findTopUsers(org.springframework.data.domain.Pageable pageable);

    default List<User> findTopUsers(int limit) {
        return findTopUsers(org.springframework.data.domain.PageRequest.of(0, limit));
    }
}