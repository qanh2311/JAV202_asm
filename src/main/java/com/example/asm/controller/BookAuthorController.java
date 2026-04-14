package com.example.asm.controller;

import com.example.asm.model.BookAuthor;
import com.example.asm.repository.AuthorRepo;
import com.example.asm.repository.BookAuthorRepo;
import com.example.asm.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/book-author")
public class BookAuthorController {
    @Autowired private BookAuthorRepo bookAuthorRepo;
    @Autowired private BookRepo bookRepo;
    @Autowired private AuthorRepo authorRepo;

    private void loadCombos(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("authors", authorRepo.findAll());
    }

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<BookAuthor> data = bookAuthorRepo.findAll(PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        loadCombos(model);
        return "book-author";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute BookAuthor ba) {
        bookAuthorRepo.save(ba);
        return "redirect:/book-author/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        bookAuthorRepo.deleteById(id);
        return "redirect:/book-author/show";
    }
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        // 1. Tìm bản ghi liên kết theo ID
        BookAuthor ba = bookAuthorRepo.findById(id).orElse(null);
        model.addAttribute("bookAuthor", ba);

        model.addAttribute("books", bookRepo.findAll());
        model.addAttribute("authors", authorRepo.findAll());

        return "book-author-detail"; // Trang chỉnh sửa
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("bookAuthor") BookAuthor ba) {
        // Hibernate tự động update nhờ cái ID ẩn trong Form
        bookAuthorRepo.save(ba);
        return "redirect:/book-author/show";
    }

    // Search theo Tên Tác Giả
    @GetMapping("/search-name")
    public String searchName(Model model, @RequestParam("authorName") String name) {
        Page<BookAuthor> data = bookAuthorRepo.findByAuthorName(name, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("authorTxt", name);
        loadCombos(model);
        return "book-author";
    }

    // Search theo Số lượng
    @GetMapping("/search-qty")
    public String searchQty(Model model, @RequestParam("min") Integer min, @RequestParam("max") Integer max) {
        Page<BookAuthor> data = bookAuthorRepo.findByBookQty(min, max, PageRequest.of(0, 10));
        model.addAttribute("list", data.getContent());
        model.addAttribute("minNum", min);
        model.addAttribute("maxNum", max);
        loadCombos(model);
        return "book-author";
    }
}