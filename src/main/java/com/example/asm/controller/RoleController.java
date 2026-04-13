package com.example.asm.controller;

import com.example.asm.model.Role;
import com.example.asm.repository.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class RoleController {
    @Autowired
    RoleRepo roleRepo;

    @GetMapping("/role/show")
    public String showRole(Model model, @RequestParam(value = "page", defaultValue = "0") Integer page) {
        Pageable pageable = PageRequest.of(page, 3);

        Page<Role> rolePage = roleRepo.findByStatus(1, pageable);

        model.addAttribute("roles", rolePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", rolePage.getTotalPages());

        return "role";
    }

    @PostMapping("/role/add")
    public String addRole(Model model, Role role) {
        model.addAttribute("role", new Role());
        roleRepo.save(role);
        return "redirect:/role/show?page=0";
    }

    @GetMapping("/role/delete")
    public String deleteRole(@RequestParam("id") Integer id) {
        Role role = roleRepo.findById(id).orElse(null);
        if (role != null) {
            role.setStatus(0);
            roleRepo.save(role);
        }
        return "redirect:/role/show?page=0";
    }

    @GetMapping("/role/detail")
    public String detailRole(Model model, @RequestParam("id") Integer id) {
        Role role = roleRepo.findById(id).orElse(null);
        model.addAttribute("role", role);
        return "role-detail";
    }

    @PostMapping("/role/update")
    public String updateRole(Role role) {
        role.setStatus(1);
        roleRepo.save(role);
        return "redirect:/role/show?page=0";
    }

    @GetMapping("/role/search-name")
    public String searchByName(Model model,
                               @RequestParam("name") String name,
                               @RequestParam(value = "page", defaultValue = "0") Integer page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Role> rolePage = roleRepo.searchByName(name, pageable);

        model.addAttribute("roles", rolePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", rolePage.getTotalPages());
        return "role";
    }

    @GetMapping("/role/search-reservation")
    public String searchByReservation(Model model,
                                      @RequestParam("limit1") Integer limit1,
                                      @RequestParam("limit2") Integer limit2,
                                      @RequestParam(value = "page", defaultValue = "0") Integer page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Role> rolePage = roleRepo.searchByMaxReservation(limit1, limit2, pageable);

        model.addAttribute("roles", rolePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", rolePage.getTotalPages());
        return "role";
    }
}
