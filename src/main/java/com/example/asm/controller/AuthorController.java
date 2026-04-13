package com.example.asm.controller;

import com.example.asm.model.Author;
import com.example.asm.repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    AuthorRepo authorRepo;

    // 1. Hiển thị danh sách chính
    @GetMapping("/show")
    public String show(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Author> authorPage = authorRepo.findAllActive(pageable);

        model.addAttribute("list", authorPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", authorPage.getTotalPages());
        return "author";
    }

    // 2. Tìm kiếm theo tên (Loại 1) [cite: 37]
    @GetMapping("/search-name")
    public String searchName(Model model,
                             @RequestParam("name") String name,
                             @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Author> result = authorRepo.searchByName(name, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("searchName", name); // Để giữ lại giá trị trên ô input
        return "author";
    }

    // 3. Lọc theo giải thưởng (Loại 2) [cite: 40]

    @GetMapping("/search-awards")
    public String searchAwards(Model model,
                               @RequestParam("minAwards") Integer min,
                               @RequestParam("maxAwards") Integer max,
                               @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 3);
        Page<Author> result = authorRepo.filterByAwardsRange(min, max, pageable);

        model.addAttribute("list", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());

        // Hai cái này cực quan trọng để Thymeleaf không bị lỗi khi render lại form
        model.addAttribute("minAwards", min);
        model.addAttribute("maxAwards", max);

        return "author"; // Tên file HTML của mày
    }

    // 4. Thêm mới [cite: 31, 49]
    @PostMapping("/add")
    public String add(Author author) {
        author.setStatusdelete(1);
        authorRepo.save(author);
        return "redirect:/author/show?page=0";
    }

    // 5. Xem chi tiết để sửa [cite: 35, 53]
    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") Integer id) {
        Author a = authorRepo.findById(id).orElse(null);
        model.addAttribute("author", a);
        return "author-detail";
    }

    // 6. Cập nhật [cite: 36, 54]
    @PostMapping("/update")
    public String update(Author author) {
        author.setStatusdelete(1);
        authorRepo.save(author);
        return "redirect:/author/show?page=0";
    }

    // 7. Xóa mềm [cite: 32, 50]
    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        Author a = authorRepo.findById(id).orElse(null);
        if (a != null) {
            a.setStatusdelete(0);
            authorRepo.save(a);
        }
        return "redirect:/author/show?page=0";
    }
}