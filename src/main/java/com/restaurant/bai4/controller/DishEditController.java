package com.restaurant.bai4.controller;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3")
public class DishEditController {

    private final DishEditService dishEditService;

    public DishEditController(DishEditService dishEditService) {
        this.dishEditService = dishEditService;
    }

    // Hiển thị form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Dish dish = dishEditService.findById(id);
        if (dish == null) {
            model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }
        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    // Xử lý cập nhật
    @PostMapping("/edit/{id}")
    public String updateDish(@PathVariable Long id, @ModelAttribute Dish dish, Model model) {
        boolean updated = dishEditService.updateDish(id, dish);
        if (!updated) {
            model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai2/dishes";
        }
        return "redirect:/bai2/dishes";
    }
}
