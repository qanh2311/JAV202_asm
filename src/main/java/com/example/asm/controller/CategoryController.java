package com.example.asm.controller;

import com.example.asm.model.Category;
import com.example.asm.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired private CategoryRepo categoryRepo;

    // 1. SHOW - Lấy danh sách đang hiện (status = 1)
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Category> data = categoryRepo.findAllActive(pageable); // Mày nhớ viết hàm này trong Repo
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        return "category";
    }

    // 2. ADD
    @PostMapping("/add")
    public String add(@ModelAttribute("category") Category c) {
        c.setStatus(1);
        categoryRepo.save(c);
        return "redirect:/category/show";
    }

    // 3. DETAIL
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        model.addAttribute("category", categoryRepo.findById(id).orElse(null));
        return "category-detail";
    }

    // 4. UPDATE
    @PostMapping("/update")
    public String update(@ModelAttribute("category") Category c) {
        categoryRepo.save(c);
        return "redirect:/category/show";
    }

    // 5. DELETE (Thực chất là ẨN)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Category c = categoryRepo.findById(id).orElse(null);
        if (c != null) {
            c.setStatus(0); // Ẩn bản ghi
            categoryRepo.save(c);
        }
        return "redirect:/category/show";
    }

    // 6. SEARCH NAME
    @GetMapping("/search-name")
    public String searchName(Model model, @RequestParam("name") String name, @RequestParam(defaultValue = "0") int page) {
        Page<Category> data = categoryRepo.searchByName(name, PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        return "category";
    }

    // 7. SEARCH TOTAL BOOKS (MIN-MAX)
    @GetMapping("/search-total")
    public String searchTotal(Model model, @RequestParam("min") Integer min, @RequestParam("max") Integer max, @RequestParam(defaultValue = "0") int page) {
        Page<Category> data = categoryRepo.searchByTotalBooks(min, max, PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        return "category";
    }
}
