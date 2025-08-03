package com.example.calculationcalories.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.calculationcalories.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // 必要ならユーザー検索用メソッドを追加
    User findByEmail(String email);
}
