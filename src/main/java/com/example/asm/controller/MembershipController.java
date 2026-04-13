package com.example.asm.controller;

import com.example.asm.model.Membership;
import com.example.asm.repository.MembershipRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/membership")
public class MembershipController {

    @Autowired
    private MembershipRepo membershipRepo;

    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3); // Phân trang 3 dòng/trang [cite: 45]
        Page<Membership> membershipPage = membershipRepo.findAllActive(pageable);

        model.addAttribute("list", membershipPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", membershipPage.getTotalPages());
        return "membership";
    }

    @PostMapping("/add")
    public String add(Membership m) {
        m.setStatusdelete(1);
        membershipRepo.save(m);
        return "redirect:/membership/show";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        model.addAttribute("membership", membershipRepo.findById(id).orElse(null));
        return "membership-detail";
    }

    @PostMapping("/update")
    public String update(Membership m) {
        m.setStatusdelete(1);
        membershipRepo.save(m);
        return "redirect:/membership/show";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Membership m = membershipRepo.findById(id).orElse(null);
        if (m != null) {
            m.setStatusdelete(0); // Xóa mềm [cite: 32, 51]
            membershipRepo.save(m);
        }
        return "redirect:/membership/show";
    }

    @GetMapping("/search-status")
    public String searchStatus(Model model, @RequestParam("status") String status, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Membership> result = membershipRepo.searchByStatus(status, pageable);
        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        return "membership";
    }

    @GetMapping("/search-range")
    public String searchRange(Model model, @RequestParam("min") Integer min, @RequestParam("max") Integer max, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Membership> result = membershipRepo.searchByMaxLoanRange(min, max, pageable);
        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        return "membership";
    }
}