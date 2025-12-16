package com.example.dietmanager.service;

import com.example.dietmanager.entity.DietPlan;
import com.example.dietmanager.entity.User;
import com.example.dietmanager.repository.DietPlanRepository;
import com.example.dietmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DietPlanService {

    @Autowired
    private DietPlanRepository dietPlanRepository;

    @Autowired
    private UserRepository userRepository;

    public List<DietPlan> getDietPlansByUserId(Long userId) {
        return dietPlanRepository.findByUserId(userId);
    }

    public DietPlan saveDietPlan(DietPlan plan, Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        plan.setUser(user);
        return dietPlanRepository.save(plan);
    }

    public void deleteDietPlan(Long id) {
        dietPlanRepository.deleteById(id);
    }
}