package com.example.asm.controller;

import com.example.asm.model.Book;
import com.example.asm.repository.BookRepo;
import com.example.asm.repository.CategoryRepo;
import com.example.asm.repository.PublisherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/book")
public class BookController {
    @Autowired private BookRepo bookRepo;
    @Autowired private CategoryRepo categoryRepo;
    @Autowired private PublisherRepo publisherRepo;

    private void loadCombos(Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        model.addAttribute("publishers", publisherRepo.findAll());
    }

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Book> data = bookRepo.findAllActive(PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());

        // --- THÊM DÒNG NÀY VÀO ---
        model.addAttribute("book", new Book());
        // -------------------------

        loadCombos(model);
        return "book";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Book book) {
        book.setStatusdelete(1);
        bookRepo.save(book);
        return "redirect:/book/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Book b = bookRepo.findById(id).orElse(null);
        if (b != null) {
            b.setStatusdelete(0); // Xóa ảo
            bookRepo.save(b);
        }
        return "redirect:/book/show";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        // 1. Tìm quyển sách theo ID
        Book b = bookRepo.findById(id).orElse(null);
        model.addAttribute("book", b);

        // 2. Load lại các ComboBox để sếp sửa được Category/Publisher
        loadCombos(model);
        return "book-detail"; // File HTML trang sửa
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("book") Book book) {
        // Hibernate sẽ tự Update vì trong Form đã có ID ẩn
        bookRepo.save(book);
        return "redirect:/book/show";
    }

    @GetMapping("/search")
    public String search(Model model, @RequestParam(required = false) String title,
                         @RequestParam(required = false) Integer min,
                         @RequestParam(required = false) Integer max,
                         @RequestParam(defaultValue = "0") int page) {
        String titleTxt = (title == null) ? "" : title;
        Integer minVal = (min == null) ? 0 : min;
        Integer maxVal = (max == null) ? 999 : max;

        Page<Book> data = bookRepo.searchAdvanced(titleTxt, minVal, maxVal, PageRequest.of(page, 5));
        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("titleSearch", title);
        model.addAttribute("minSearch", min);
        model.addAttribute("maxSearch", max);
        loadCombos(model);
        return "book";
    }
}