package com.example.asm.controller;

import com.example.asm.model.Reservation;
import com.example.asm.repository.BookRepo;
import com.example.asm.repository.ReservationRepo;
import com.example.asm.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservation")
public class ReservationController {

    @Autowired private ReservationRepo reservationRepo;
    @Autowired private UserRepo userRepo;
    @Autowired private BookRepo bookRepo;

    // Hàm phụ trợ để đổ dữ liệu cho các Dropdown trên Form
    private void loadDropdowns(Model model) {
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("books", bookRepo.findAll());
    }

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Reservation> data = reservationRepo.findAll(PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        loadDropdowns(model); // Hiện đủ User và Book
        return "reservation";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Reservation res) {
        reservationRepo.save(res);
        return "redirect:/reservation/show?page=0";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        reservationRepo.deleteById(id);
        return "redirect:/reservation/show?page=0";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        model.addAttribute("res", reservationRepo.findById(id).orElse(null));
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("books", bookRepo.findAll());
        return "reservation-detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("res") Reservation res) {
        // Lưu đủ 7 trường vào DB
        reservationRepo.save(res);
        return "redirect:/reservation/show?page=0";
    }
    @GetMapping("/search-user")
    public String searchUser(Model model, @RequestParam("userId") Integer userId) {
        Page<Reservation> data = reservationRepo.searchByUserId(userId, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("totalPages", data.getTotalPages());
        loadDropdowns(model);
        return "reservation";
    }

    @GetMapping("/search-date")
    public String searchDate(Model model, @RequestParam("min") String min, @RequestParam("max") String max) {
        // Cộng thêm giờ để tìm kiếm chính xác trong ngày
        Page<Reservation> data = reservationRepo.searchByDateRange(min + " 00:00:00", max + " 23:59:59", PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("totalPages", data.getTotalPages());
        loadDropdowns(model);
        return "reservation";
    }
}