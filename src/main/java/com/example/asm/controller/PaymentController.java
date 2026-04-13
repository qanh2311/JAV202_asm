package com.example.asm.controller;

import com.example.asm.model.Payment;
import com.example.asm.repository.FineRepo;
import com.example.asm.repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {
    @Autowired private PaymentRepo paymentRepo;
    @Autowired private FineRepo fineRepo;

    private void loadInitialData(Model model) {
        model.addAttribute("fines", fineRepo.findAll());
    }

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Payment> data = paymentRepo.findAll(PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        loadInitialData(model);
        return "payment";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Payment p) {
        paymentRepo.save(p);
        return "redirect:/payment/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        paymentRepo.deleteById(id);
        return "redirect:/payment/show";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        model.addAttribute("payment", paymentRepo.findById(id).orElse(null));
        loadInitialData(model);
        return "payment-detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Payment p) {
        paymentRepo.save(p);
        return "redirect:/payment/show";
    }

    @GetMapping("/search-method")
    public String searchMethod(Model model, @RequestParam("method") String method) {
        Page<Payment> data = paymentRepo.searchByMethod(method, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        loadInitialData(model);
        return "payment";
    }

    @GetMapping("/search-date")
    public String searchDate(Model model, @RequestParam("min") String min, @RequestParam("max") String max) {
        Page<Payment> data = paymentRepo.searchByDateRange(min + " 00:00:00", max + " 23:59:59", PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        loadInitialData(model);
        return "payment";
    }
}