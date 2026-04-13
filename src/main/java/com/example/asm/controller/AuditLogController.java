package com.example.asm.controller;

import com.example.asm.model.AuditLog;
import com.example.asm.repository.AuditLogRepo;
import com.example.asm.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@Controller
@RequestMapping("/audit-log")
public class AuditLogController {

    @Autowired
    AuditLogRepo auditLogRepo;

    @Autowired
    UserRepo userRepo;

    // 1. Hiển thị danh sách (Phân trang 5 dòng cho dễ nhìn)
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<AuditLog> logPage = auditLogRepo.findAll(pageable);

        model.addAttribute("list", logPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", logPage.getTotalPages());
        model.addAttribute("users", userRepo.findAll());
        return "audit-log";
    }

    // 2. Thêm mới
    @PostMapping("/add")
    public String add(AuditLog log) {
        log.setTimestamp(new Date());
        auditLogRepo.save(log);
        return "redirect:/audit-log/show?page=0";
    }

    // 3. Xóa thật (Delete vật lý)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        auditLogRepo.deleteById(id);
        return "redirect:/audit-log/show?page=0";
    }

    // 4. Chi tiết để sửa
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        model.addAttribute("log", auditLogRepo.findById(id).orElse(null));
        model.addAttribute("users", userRepo.findAll());
        return "audit-log-detail";
    }

    // 5. Cập nhật
    @PostMapping("/update")
    public String update(AuditLog log) {
        auditLogRepo.save(log);
        return "redirect:/audit-log/show?page=0";
    }

    // 6. Tìm kiếm loại 1: Theo Action
    @GetMapping("/search-action")
    public String searchAction(Model model, @RequestParam("action") String action, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<AuditLog> result = auditLogRepo.searchByAction(action, pageable);
        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("users", userRepo.findAll());
        return "audit-log";
    }

    // 7. Tìm kiếm loại 2: Theo Target Type
    @GetMapping("/search-date") // Đổi tên mapping cho rõ nghĩa
    public String searchByDate(Model model,
                               @RequestParam("minDate") String minDate,
                               @RequestParam("maxDate") String maxDate,
                               @RequestParam(defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 5);

        // Thêm giờ vào để tìm kiếm bao quát hết cả ngày (từ 00:00:00 đến 23:59:59)
        String start = minDate + " 00:00:00";
        String end = maxDate + " 23:59:59";

        Page<AuditLog> result = auditLogRepo.searchByTimestampRange(start, end, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());

        // Gửi lại giá trị để giữ trên input sau khi bấm Search
        model.addAttribute("minDate", minDate);
        model.addAttribute("maxDate", maxDate);

        model.addAttribute("users", userRepo.findAll());
        return "audit-log";
    }
}