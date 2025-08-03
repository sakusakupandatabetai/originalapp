package com.example.calculationcalories.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.calculationcalories.entity.User;
import com.example.calculationcalories.repository.UserRepository;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    /** /user/profile にアクセスされたらデフォルトIDへリダイレクト */
    @GetMapping("/profile")
    public String redirectToDefaultProfile() {
    	System.out.print("★25行目★");
        Long defaultUserId = 1L;  // 初期表示するユーザーID
        return "redirect:/user/profile/" + defaultUserId;
    }

    /** /profile からもアクセスできるようにルートマッピングを追加 */
    @GetMapping("/../profile")
    public String redirectFromRootProfile() {
    	System.out.print("★33行目★");
        return "redirect:/user/profile";
    }

    /** ID付きプロフィール表示 */
    @GetMapping("/profile/{id}")
    public String showProfile(@PathVariable Long id, Model model) {
        User user = userRepo.findById(id).orElse(new User());
        model.addAttribute("user", user);
        model.addAttribute("username", user.getName());
        return "profile";  // src/main/resources/templates/profile.html
    }

    /** プロフィール編集保存 */
    @PostMapping("/profile/save")
    public String saveProfile(@ModelAttribute User user) {
        userRepo.save(user);
        return "redirect:/user/profile/" + user.getId();
    }
}
