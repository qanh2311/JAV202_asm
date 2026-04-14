package com.example.asm.controller;

import com.example.asm.model.BookPublisher;
import com.example.asm.repository.BookPublisherRepo;
import com.example.asm.repository.BookRepo;
import com.example.asm.repository.PublisherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/book-publisher")
public class BookPublisherController {

    @Autowired private BookPublisherRepo bpRepo;
    @Autowired private BookRepo bookRepo;
    @Autowired private PublisherRepo pubRepo;

    // Load combo box sách và nhà xuất bản cho các form
    private void loadCombos(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("publishers", pubRepo.findAll());
    }

    // 1. Hiển thị danh sách chính
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        // Mỗi trang 5 dòng
        Pageable pageable = PageRequest.of(page, 5);
        Page<BookPublisher> data = bpRepo.findAll(pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());

        loadCombos(model);
        return "book-publisher";
    }

    // 2. Thêm mới
    @PostMapping("/add")
    public String add(@ModelAttribute BookPublisher bp) {
        if (bp.getPublishDate() == null) bp.setPublishDate(LocalDate.now());
        bp.setStatus(1);
        bpRepo.save(bp);
        return "redirect:/book-publisher/show";
    }

    // 3. Xem chi tiết / Update (Đổ dữ liệu lên trang riêng)
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        BookPublisher bp = bpRepo.findById(id).orElse(null);
        model.addAttribute("bp", bp);
        loadCombos(model);
        return "book-publisher-detail";
    }

    // 4. Thực hiện cập nhật
    @PostMapping("/update")
    public String update(@ModelAttribute BookPublisher bp) {
        bpRepo.save(bp);
        return "redirect:/book-publisher/show";
    }

    // 5. Xóa (Sếp có thể đổi sang xóa ẩn status = 0 nếu muốn)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        bpRepo.deleteById(id);
        return "redirect:/book-publisher/show";
    }

    // 6. Search theo tên sách (Bên trái)
    @GetMapping("/search-name")
    public String searchName(Model model, @RequestParam("kw") String kw) {
        Page<BookPublisher> data = bpRepo.findByBookTitle(kw, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("kw", kw);
        model.addAttribute("totalPages", 0);
        loadCombos(model);
        return "book-publisher";
    }

    // 7. Search theo Min-Max ID (Bên phải)
    @GetMapping("/search-range")
    public String searchRange(Model model, @RequestParam("min") Integer min, @RequestParam("max") Integer max) {
        Page<BookPublisher> data = bpRepo.findByIdRange(min, max, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("minVal", min);
        model.addAttribute("maxVal", max);
        model.addAttribute("totalPages", 0);
        loadCombos(model);
        return "book-publisher";
    }
}