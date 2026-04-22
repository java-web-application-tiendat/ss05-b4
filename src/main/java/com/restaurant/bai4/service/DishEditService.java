package com.restaurant.bai4.service;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DishEditService {

    private final Map<Long, Dish> dishRepo = new HashMap<>();

    public DishEditService() {
        dishRepo.put(1L, new Dish(1L, "Phở bò", 45000.0, true));
        dishRepo.put(2L, new Dish(2L, "Bún chả", 40000.0, false));
    }

    public Dish findById(Long id) {
        return dishRepo.get(id);
    }

    public boolean updateDish(Long id, Dish updatedDish) {
        if (!dishRepo.containsKey(id)) return false;
        dishRepo.put(id, updatedDish);
        return true;
    }
}
