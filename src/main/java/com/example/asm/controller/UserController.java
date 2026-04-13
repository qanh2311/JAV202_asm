package com.example.asm.controller;

import com.example.asm.model.User;
import com.example.asm.repository.UserRepo;
import com.example.asm.repository.MembershipRepo;
import com.example.asm.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private MembershipRepo membershipRepo;

    @Autowired
    private RoleRepo roleRepo;

    // 1. Hiển thị danh sách (phân trang 3 dòng/trang cho giống Role)
    @GetMapping("/user/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<User> userPage = userRepo.findByStatusdelete(1, pageable);

        model.addAttribute("list", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());

        // Load data cho các select-box
        model.addAttribute("roles", roleRepo.findAll());
        model.addAttribute("memberships", membershipRepo.findAll());
        return "user";
    }

    // 2. Thêm mới
    @PostMapping("/user/add")
    public String add(User user) {
        user.setStatusdelete(1);
        userRepo.save(user);
        return "redirect:/user/show?page=0";
    }

    // 3. Xóa mềm (statusdelete = 0)
    @GetMapping("/user/delete")
    public String delete(@RequestParam("id") Integer id) {
        User u = userRepo.findById(id).orElse(null);
        if (u != null) {
            u.setStatusdelete(0);
            userRepo.save(u);
        }
        return "redirect:/user/show?page=0";
    }

    // 4. Xem chi tiết
    @GetMapping("/user/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        User u = userRepo.findById(id).orElse(null);
        model.addAttribute("user", u);
        model.addAttribute("roles", roleRepo.findAll());
        model.addAttribute("memberships", membershipRepo.findAll());
        return "user-detail";
    }

    // 5. Cập nhật
    @PostMapping("/user/update")
    public String update(User user) {
        user.setStatusdelete(1);
        userRepo.save(user);
        return "redirect:/user/show?page=0";
    }

    // 6. Tìm kiếm theo tên
    @GetMapping("/user/search-name")
    public String searchName(Model model,
                             @RequestParam("name") String name,
                             @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<User> userPage = userRepo.searchByName(name, pageable);

        model.addAttribute("list", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());
        model.addAttribute("memberships", membershipRepo.findAll());
        return "user";
    }

    // 7. Lọc theo Membership
    @GetMapping("/user/search-reservation") // Đổi tên mapping cho đúng nghĩa
    public String searchReservationLimit(Model model,
                                         @RequestParam("minLimit") Integer min,
                                         @RequestParam("maxLimit") Integer max,
                                         @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        // Gọi repo mới sửa ở trên
        Page<User> userPage = userRepo.searchByReservationLimitRange(min, max, pageable);

        model.addAttribute("list", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());

        // Gửi lại min/max để hiển thị lại trên ô input nếu cần
        model.addAttribute("minLimit", min);
        model.addAttribute("maxLimit", max);

        model.addAttribute("memberships", membershipRepo.findAll());
        return "user";
    }
}