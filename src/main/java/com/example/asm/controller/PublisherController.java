package com.example.asm.controller;

import com.example.asm.model.Publisher;
import com.example.asm.repository.PublisherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/publisher")
public class PublisherController {

    @Autowired
    private PublisherRepo publisherRepo;

    // 1. HIỂN THỊ DANH SÁCH (Chỉ lấy status = 1)
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        // Gọi hàm lọc status = 1 trong Repo
        Page<Publisher> data = publisherRepo.findAllActive(pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        return "publisher";
    }

    // 2. THÊM MỚI (Mặc định status = 1)
    @PostMapping("/add")
    public String add(@ModelAttribute("publisher") Publisher p) {
        p.setStatus(1);
        publisherRepo.save(p);
        return "redirect:/publisher/show";
    }

    // 3. CHI TIẾT (Đổ dữ liệu lên form Sửa)
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        Publisher p = publisherRepo.findById(id).orElse(null);
        model.addAttribute("publisher", p);
        return "publisher-detail";
    }

    // 4. CẬP NHẬT (Giữ nguyên ID và Status)
    @PostMapping("/update")
    public String update(@ModelAttribute("publisher") Publisher p) {
        // status đã được gửi kèm qua thẻ hidden trong HTML detail
        publisherRepo.save(p);
        return "redirect:/publisher/show?page=0";
    }

    // 5. ẨN (Soft Delete - Thực chất là Update status = 0)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Publisher p = publisherRepo.findById(id).orElse(null);
        if (p != null) {
            p.setStatus(0); // Chuyển sang 0 để ẩn khỏi danh sách
            publisherRepo.save(p);
        }
        return "redirect:/publisher/show";
    }

    // 6. TÌM KIẾM THEO TÊN (Kèm status = 1)
    @GetMapping("/search-name")
    public String searchName(Model model,
                             @RequestParam("name") String name,
                             @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Publisher> result = publisherRepo.searchByName(name, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("nameSearch", name);
        return "publisher";
    }

    // 7. TÌM KIẾM THEO KHOẢNG SÁCH (Min-Max + status = 1)
    @GetMapping("/search-total")
    public String searchTotal(Model model,
                              @RequestParam("min") Integer min,
                              @RequestParam("max") Integer max,
                              @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Publisher> result = publisherRepo.searchByTotalRange(min, max, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("minBooks", min);
        model.addAttribute("maxBooks", max);
        return "publisher";
    }
}