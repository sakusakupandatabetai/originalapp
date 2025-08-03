package com.example.calculationcalories.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.calculationcalories.repository.ExerciseLogRepository;

@Controller
public class StatsController {

    @Autowired
    private ExerciseLogRepository logRepo;

    @GetMapping("/stats")
    public String showStats(Model model) {

        // 日別データ
        List<String> barLabels = logRepo.sumCaloriesByDate().stream()
                .map(r -> r[0].toString())
                .collect(Collectors.toList());
        List<Double> barValues = logRepo.sumCaloriesByDate().stream()
                .map(r -> Double.valueOf(r[1].toString()))
                .collect(Collectors.toList());

        // 種目別データ
        List<String> pieLabels = logRepo.sumCaloriesByExercise().stream()
                .map(r -> r[0].toString())
                .collect(Collectors.toList());
        List<Double> pieValues = logRepo.sumCaloriesByExercise().stream()
                .map(r -> Double.valueOf(r[1].toString()))
                .collect(Collectors.toList());

        model.addAttribute("barLabels", barLabels);
        model.addAttribute("barValues", barValues);
        model.addAttribute("pieLabels", pieLabels);
        model.addAttribute("pieValues", pieValues);

        return "stats";
    }
}
