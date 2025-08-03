package com.example.calculationcalories.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.calculationcalories.entity.Exercise;
import com.example.calculationcalories.entity.ExerciseLog;
import com.example.calculationcalories.entity.User;
import com.example.calculationcalories.repository.ExerciseLogRepository;

@Service
public class ExerciseService {

    @Autowired
    private ExerciseLogRepository logRepo;

    /** カロリー計算式：METs × 体重(kg) × 時間 × 1.05 */
    public double calculateCalories(double mets, double weight, double duration) {
        return mets * weight * duration * 1.05;
    }

    /** 運動ログ保存 */
    public ExerciseLog saveLog(User user, Exercise ex, double duration) {
        double calories = calculateCalories(ex.getMets(), user.getWeight(), duration);
        ExerciseLog log = new ExerciseLog();
        log.setUser(user);
        log.setExercise(ex);
        log.setDuration(duration);
        log.setCalories(calories);
        log.setDate(LocalDate.now());
        return logRepo.save(log);
    }
}
