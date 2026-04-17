package com.example.lab.controller;

import com.example.lab.model.dto.BorrowRequestDto;
import com.example.lab.model.entity.Equipment;
import com.example.lab.model.entity.MockDataStore;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class StudentController {

    @GetMapping
    public String list(Model model) {
        model.addAttribute("equipments", MockDataStore.equipments.values());
        return "equipment-list";
    }

    @GetMapping("/borrow/{id}")
    public String show(@PathVariable("id") String id, Model model) {
        BorrowRequestDto dto = new BorrowRequestDto();
        dto.setEquipmentId(id);
        model.addAttribute("dto", dto);
        model.addAttribute("equipment", MockDataStore.equipments.get(id));
        return "borrow-form";
    }

    @PostMapping("/borrow")
    public String save(@Valid @ModelAttribute("dto") BorrowRequestDto dto,
                       BindingResult result,
                       Model model,
                       RedirectAttributes ra) {

        Equipment eq = MockDataStore.equipments.get(dto.getEquipmentId());

        if (dto.getQuantity() != null && eq != null && dto.getQuantity() > eq.getStock()) {
            result.rejectValue("quantity", "err", "số lượng vượt quá tồn kho (" + eq.getStock() + ")");
        }

        if (result.hasErrors()) {
            model.addAttribute("equipment", eq);
            return "borrow-form";
        }

        MockDataStore.reservations.add(dto);
        ra.addFlashAttribute("msg", "đăng ký thành công thiết bị: " + eq.getName());
        return "redirect:/";
    }
}