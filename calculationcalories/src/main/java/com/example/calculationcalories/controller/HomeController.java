package com.example.calculationcalories.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        // 今日の日付を動的に取得
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年M月d日 EEEE"); // 曜日付き
        String formattedDate = today.format(formatter);

        model.addAttribute("today", formattedDate);

        // 空の記録リストを用意
        model.addAttribute("records", List.of());

        return "index";
    }
}

