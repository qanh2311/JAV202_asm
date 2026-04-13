package com.example.asm.controller;

import com.example.asm.model.Fine;
import com.example.asm.repository.FineRepo;
import com.example.asm.repository.LoanRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fine")
public class FineController {

    @Autowired private FineRepo fineRepo;
    @Autowired private LoanRepo loanRepo;

    // 1. SHOW - Chỉ hiện những thằng statusdelete = 1
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 2);
        Page<Fine> finePage = fineRepo.findAllActive(pageable);

        model.addAttribute("list", finePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", finePage.getTotalPages());
        model.addAttribute("loans", loanRepo.findAll());
        return "fine";
    }

    // 2. ADD - Thêm mới mặc định statusdelete = 1
    @PostMapping("/add")
    public String add(@ModelAttribute("fine") Fine fine) {
        fine.setStatusdelete(1);
        fineRepo.save(fine);
        return "redirect:/fine/show";
    }

    // 3. DETAIL - Lấy dữ liệu đổ vào form Update
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        Fine f = fineRepo.findById(id).orElse(null);
        model.addAttribute("fine", f);
        model.addAttribute("loans", loanRepo.findAll()); // Để đổ vào select chọn Loan
        return "fine-detail";
    }

    // 4. UPDATE - Quan trọng nhất là giữ ID và StatusDelete
    @PostMapping("/update")
    public String update(@ModelAttribute("fine") Fine fine) {
        // Hibernate thấy có ID nó sẽ tự thực hiện câu lệnh UPDATE
        // statusdelete đã được gửi kèm qua thẻ <input type="hidden"> trong HTML
        fineRepo.save(fine);
        return "redirect:/fine/show?page=0";
    }

    // 5. DELETE - Thực chất là ẨN (Soft Delete)
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Fine f = fineRepo.findById(id).orElse(null);
        if (f != null) {
            f.setStatusdelete(0); // Đổi trạng thái để ẩn khỏi bảng
            fineRepo.save(f);
        }
        return "redirect:/fine/show";
    }

    // 6. SEARCH DATE (MIN-MAX) - Kèm điều kiện ẩn
    @GetMapping("/search-date")
    public String searchDate(Model model,
                             @RequestParam("min") String min,
                             @RequestParam("max") String max,
                             @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);
        // Nhớ cộng thêm giờ để lọc trọn vẹn ngày
        Page<Fine> result = fineRepo.searchByDueDateRange(min + " 00:00:00", max + " 23:59:59", pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("loans", loanRepo.findAll());
        return "fine";
    }

    @GetMapping("/search-status")
    public String searchStatus(Model model,
                               @RequestParam("status") String status,
                               @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 5);

        // Gọi repo lọc theo status và statusdelete = 1
        Page<Fine> result = fineRepo.searchByStatus(status, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());

        // Giữ lại giá trị đã chọn trên giao diện
        model.addAttribute("currentStatus", status);

        // Đừng quên đổ lại list loans nếu form add của mày nằm chung trang này
        model.addAttribute("loans", loanRepo.findAll());

        return "fine"; // Trả về trang fine.html
    }
}