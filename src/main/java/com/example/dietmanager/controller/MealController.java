package com.example.dietmanager.controller;

import com.example.dietmanager.entity.User;
import com.example.dietmanager.entity.Meal;
import com.example.dietmanager.service.UserService;
import com.example.dietmanager.service.MealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MealController {

    @Autowired
    private UserService userService;

    @Autowired
    private MealService mealService;

    @GetMapping("/meals")
    public String meals(Authentication authentication, Model model) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("user", user);
        model.addAttribute("meals", mealService.getMealsByUserId(user.getId()));
        model.addAttribute("newMeal", new Meal());
        model.addAttribute("totalCalories", mealService.getTotalCaloriesByUserId(user.getId()));
        return "meals";
    }

    @PostMapping("/meals")
    public String addMeal(@ModelAttribute Meal meal, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        mealService.saveMeal(meal, user.getId());
        return "redirect:/meals";
    }

    @GetMapping("/meals/delete/{id}")
    public String deleteMeal(@PathVariable Long id) {
        mealService.deleteMeal(id);
        return "redirect:/meals";
    }
}