package com.example.dietmanager.service;

import com.example.dietmanager.entity.Meal;
import com.example.dietmanager.entity.User;
import com.example.dietmanager.repository.MealRepository;
import com.example.dietmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MealService {
    
    @Autowired
    private MealRepository mealRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Meal> getMealsByUserId(Long userId) {
        return mealRepository.findByUserId(userId);
    }

    public Meal saveMeal(Meal meal, Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        meal.setUser(user);
        return mealRepository.save(meal);
    }

    public void deleteMeal(Long id) {
        mealRepository.deleteById(id);
    }

    public Integer getTotalCaloriesByUserId(Long userId) {
        Integer total = mealRepository.getTotalCaloriesByUserId(userId);
        return total != null ? total : 0;
    }
}