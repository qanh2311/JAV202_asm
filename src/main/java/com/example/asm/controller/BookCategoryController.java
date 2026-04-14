package com.example.asm.controller;

import com.example.asm.model.BookCategory;
import com.example.asm.repository.BookCategoryRepo;
import com.example.asm.repository.BookRepo;
import com.example.asm.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/book-category")
public class BookCategoryController {

    @Autowired private BookCategoryRepo bcRepo;
    @Autowired private BookRepo bookRepo;
    @Autowired private CategoryRepo cateRepo;

    // Load dữ liệu ban đầu
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        int pageSize = 5;
        Page<BookCategory> data = bcRepo.findAll(PageRequest.of(page, pageSize));

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());

        loadCombos(model);
        return "book-category";
    }

    // TÌM KIẾM 1: Theo tên Thể Loại
    @GetMapping("/search-name")
    public String searchName(Model model, @RequestParam("cateName") String name) {
        Page<BookCategory> data = bcRepo.findByCategoryName(name, PageRequest.of(0, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("cateTxt", name);
        loadCombos(model);
        return "book-category";
    }

    // TÌM KIẾM 2: Theo khoảng số lượng (Min-Max)
    @GetMapping("/search-qty")
    public String searchQty(Model model,
                            @RequestParam(value = "min", required = false) Integer min,
                            @RequestParam(value = "max", required = false) Integer max) {
        Integer minVal = (min == null) ? 0 : min;
        Integer maxVal = (max == null) ? 9999 : max;

        Page<BookCategory> data = bcRepo.findByBookQty(minVal, maxVal, PageRequest.of(0, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("minNum", min);
        model.addAttribute("maxNum", max);
        loadCombos(model);
        return "book-category";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute BookCategory bc) {
        bcRepo.save(bc);
        return "redirect:/book-category/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        bcRepo.deleteById(id);
        return "redirect:/book-category/show";
    }
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        BookCategory bc = bcRepo.findById(id).orElse(null);
        model.addAttribute("bookCategory", bc);


        loadCombos(model);

        return "book-category-detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("bookCategory") BookCategory bc) {
        // Lưu lại (Hibernate tự hiểu là update nhờ cái id ẩn)
        bcRepo.save(bc);
        return "redirect:/book-category/show";
    }

    private void loadCombos(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("categories", cateRepo.findAll());
    }
}