package com.example.asm.controller;

import com.example.asm.model.Loan;
import com.example.asm.repository.LoanRepo;
import com.example.asm.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/loan")
public class LoanController {

    @Autowired private LoanRepo loanRepo;
    @Autowired private UserRepo userRepo;

    // 1. HIỂN THỊ DANH SÁCH (Chỉ hiện những phiếu chưa ẩn)
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Loan> data = loanRepo.findAllActive(pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("users", userRepo.findAll()); // Để chọn user khi add
        return "loan";
    }

    // 2. THÊM MỚI (Mặc định statusdelete = 1)
    @PostMapping("/add")
    public String add(@ModelAttribute("loan") Loan loan) {
        loan.setStatusdelete(1);
        loanRepo.save(loan);
        return "redirect:/loan/show";
    }

    // 3. CHI TIẾT (Đổ dữ liệu vào trang Sửa)
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        Loan l = loanRepo.findById(id).orElse(null);
        model.addAttribute("loan", l);
        model.addAttribute("users", userRepo.findAll()); // Để đổi user nếu cần
        return "loan-detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("loan") Loan loan) {
        // 1. Fix lỗi null to boolean: Checkbox không tích sẽ gửi về null
        if (loan.getReminderSent() == null) {
            loan.setReminderSent(false);
        }

        // 2. Fix lỗi null cho các trường số (nếu người dùng xóa trắng ô input)
        if (loan.getTotalBooks() == null) loan.setTotalBooks(1);
        if (loan.getOverdueDays() == null) loan.setOverdueDays(0);
        if (loan.getFineAmount() == null) loan.setFineAmount(BigDecimal.ZERO);

        // 3. Giữ nguyên statusdelete nếu form không gửi lên (tránh mất dữ liệu)
        if (loan.getStatusdelete() == null) loan.setStatusdelete(1);

        loanRepo.save(loan);
        return "redirect:/loan/show";
    }

    // 5. ẨN (Soft Delete)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Loan l = loanRepo.findById(id).orElse(null);
        if (l != null) {
            l.setStatusdelete(0); // Ẩn khỏi hệ thống
            loanRepo.save(l);
        }
        return "redirect:/loan/show";
    }

    // 6. TÌM KIẾM THEO TRẠNG THÁI (Kèm statusdelete = 1)
    @GetMapping("/search-status")
    public String searchStatus(Model model,
                               @RequestParam("status") String st,
                               @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Loan> data = loanRepo.searchByStatus(st, pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("currentStatus", st);
        model.addAttribute("users", userRepo.findAll());
        return "loan";
    }

    // 7. TÌM KIẾM THEO KHOẢNG NGÀY MƯỢN (Min-Max + statusdelete = 1)
    @GetMapping("/search-date")
    public String searchDate(Model model,
                             @RequestParam("min") String min,
                             @RequestParam("max") String max,
                             @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        // Nhớ ép giờ để SQL Server lọc trọn vẹn cả ngày
        Page<Loan> data = loanRepo.searchByLoanDate(min + " 00:00:00", max + " 23:59:59", pageable);

        model.addAttribute("list", data.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("minDate", min);
        model.addAttribute("maxDate", max);
        model.addAttribute("users", userRepo.findAll());
        return "loan";
    }
}