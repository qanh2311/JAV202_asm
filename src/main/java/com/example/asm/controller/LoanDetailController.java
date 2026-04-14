package com.example.asm.controller;

import com.example.asm.model.LoanDetail;
import com.example.asm.repository.BookRepo;
import com.example.asm.repository.LoanDetailRepo;
import com.example.asm.repository.LoanRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/loan-detail")
public class LoanDetailController {
    @Autowired private LoanDetailRepo loanDetailRepo;
    @Autowired private LoanRepo loanRepo;
    @Autowired private BookRepo bookRepo;

    private void loadCombos(Model model) {
        model.addAttribute("loans", loanRepo.findAll());
        model.addAttribute("books", bookRepo.findAll());
    }

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<LoanDetail> data = loanDetailRepo.findAll(pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        loadCombos(model);
        return "loanDetail";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute LoanDetail ld) {
        loanDetailRepo.save(ld);
        return "redirect:/loan-detail/show";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        LoanDetail ld = loanDetailRepo.findById(id).orElse(null);
        model.addAttribute("loanDetail", ld);
        loadCombos(model);
        return "loanDetail-detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("loanDetail") LoanDetail ld) {
        loanDetailRepo.save(ld);
        return "redirect:/loan-detail/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        loanDetailRepo.deleteById(id);
        return "redirect:/loan-detail/show";
    }

    @GetMapping("/search-book")
    public String searchBook(Model model, @RequestParam("kw") String kw) {
        Page<LoanDetail> data = loanDetailRepo.findByBookTitle(kw, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("bookKw", kw);
        model.addAttribute("totalPages", 0); // Ẩn phân trang khi search
        loadCombos(model);
        return "loanDetail";
    }

    @GetMapping("/search-qty")
    public String searchQty(Model model, @RequestParam("min") Integer min, @RequestParam("max") Integer max) {
        Page<LoanDetail> data = loanDetailRepo.findByQuantityRange(min, max, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("minQty", min);
        model.addAttribute("maxQty", max);
        model.addAttribute("totalPages", 0);
        loadCombos(model);
        return "loanDetail";
    }
}