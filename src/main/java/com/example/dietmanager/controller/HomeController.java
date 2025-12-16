package com.example.dietmanager.controller;

import com.example.dietmanager.entity.User;
import com.example.dietmanager.service.UserService;
import com.example.dietmanager.service.DietPlanService;
import com.example.dietmanager.service.MealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private DietPlanService dietPlanService;

    @Autowired
    private MealService mealService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("user", user);
        model.addAttribute("dietPlansCount", dietPlanService.getDietPlansByUserId(user.getId()).size());
        model.addAttribute("mealsCount", mealService.getMealsByUserId(user.getId()).size());
        model.addAttribute("totalCalories", mealService.getTotalCaloriesByUserId(user.getId()));
        
        return "dashboard";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String name, 
                               @RequestParam(required = false) Double weight,
                               @RequestParam(required = false) Double height,
                               Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        User updatedUser = new User();
        updatedUser.setName(name);
        updatedUser.setWeight(weight);
        updatedUser.setHeight(height);
        
        userService.updateUser(user.getId(), updatedUser);
        return "redirect:/profile?updated";
    }
}