package com.re.session12_05;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorRepository repository;

    // Đọc cấu hình từ file application.properties
    @Value("${clinic.name}")
    private String clinicName;

    // 1. Hiển thị danh sách và Tìm kiếm
    @GetMapping({"/", "/doctors"})
    public String listDoctors(@RequestParam(value = "phone", required = false) String phone, Model model) {
        model.addAttribute("clinicName", clinicName);

        if (phone != null && !phone.isEmpty()) {
            model.addAttribute("doctors", repository.searchByPhone(phone));
        } else {
            model.addAttribute("doctors", repository.findAll());
        }

        // Khởi tạo object rỗng cho Form thêm mới/cập nhật
        model.addAttribute("doctorForm", new Doctor());
        return "list-doctor";
    }

    // 2. Thêm mới hoặc Cập nhật
    @PostMapping("/doctors/save")
    public String saveDoctor(@ModelAttribute("doctorForm") Doctor doctor) {
        repository.save(doctor);
        return "redirect:/doctors";
    }
}