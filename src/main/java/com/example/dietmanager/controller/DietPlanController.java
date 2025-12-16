package com.example.dietmanager.controller;

import com.example.dietmanager.entity.User;
import com.example.dietmanager.entity.DietPlan;
import com.example.dietmanager.service.UserService;
import com.example.dietmanager.service.DietPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DietPlanController {

    @Autowired
    private UserService userService;

    @Autowired
    private DietPlanService dietPlanService;

    @GetMapping("/dietplans")
    public String dietPlans(Authentication authentication, Model model) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("user", user);
        model.addAttribute("dietPlans", dietPlanService.getDietPlansByUserId(user.getId()));
        model.addAttribute("newDietPlan", new DietPlan());
        return "dietplans";
    }

    @PostMapping("/dietplans")
    public String addDietPlan(@ModelAttribute DietPlan dietPlan, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElse(null);
        
        if (user == null) {
            return "redirect:/login";
        }
        
        dietPlanService.saveDietPlan(dietPlan, user.getId());
        return "redirect:/dietplans";
    }

    @GetMapping("/dietplans/delete/{id}")
    public String deleteDietPlan(@PathVariable Long id) {
        dietPlanService.deleteDietPlan(id);
        return "redirect:/dietplans";
    }
}