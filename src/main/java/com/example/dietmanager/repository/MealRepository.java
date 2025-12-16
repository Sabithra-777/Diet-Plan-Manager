package com.example.dietmanager.repository;

import com.example.dietmanager.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Long> {
    List<Meal> findByUserId(Long userId);
    
    @Query("SELECT SUM(m.calories) FROM Meal m WHERE m.user.id = ?1")
    Integer getTotalCaloriesByUserId(Long userId);
}