package com.example.calculationcalories.controller;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.calculationcalories.entity.Exercise;
import com.example.calculationcalories.repository.ExerciseRepository;
import com.example.calculationcalories.service.ExerciseService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseService exerciseService;
    private final ExerciseRepository exerciseRepo;

    /** /input で運動入力フォームを表示 */
    @GetMapping("/input")
    public String showInputPage(Model model) {
        model.addAttribute("exercises", exerciseRepo.findAll());
        return "exerciseform";  // exerciseform.html を表示
    }

    /** /exercise のGETで運動フォームを表示（必要なら） */
    @GetMapping("/exercise")
    public String showForm(Model model) {
        model.addAttribute("exercises", exerciseRepo.findAll());
        return "exerciseform";
    }

    /** /exercise のPOSTでカロリー計算 */
    @PostMapping("/exercise")
    public String calculateCalories(@RequestParam(name = "exerciseId") Long exerciseId,
                                    @RequestParam(name = "duration") double duration,
                                    @RequestParam(name = "weight") double weight,
                                    Model model) {
        try {
            Exercise ex = exerciseRepo.findById(exerciseId)
                    .orElseThrow(() -> new NoSuchElementException("指定された運動が見つかりません"));

            double calories = exerciseService.calculateCalories(ex.getMets(), weight, duration);
            model.addAttribute("result", calories);
            model.addAttribute("exerciseName", ex.getName());
            return "exercise-result";

        } catch (NoSuchElementException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("exercises", exerciseRepo.findAll());
            return "exerciseform";  // エラー時はフォームに戻る
        }
    }
}
