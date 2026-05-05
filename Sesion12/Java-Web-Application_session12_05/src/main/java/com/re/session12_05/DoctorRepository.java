package com.re.session12_05;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class DoctorRepository {
    private List<Doctor> doctors = new ArrayList<>(Arrays.asList(
            new Doctor("D01", "BS. Trần Văn A", "0901234567", "Tim mạch", "avatar1.jpg"),
            new Doctor("D02", "BS. Lê Thị B", "0912345678", "Thần kinh", "avatar2.jpg")
    ));

    public List<Doctor> findAll() { return doctors; }

    public void save(Doctor newDoctor) {
        // Nếu trùng ID -> Cập nhật. Nếu khác ID -> Thêm mới.
        doctors.removeIf(d -> d.getId().equals(newDoctor.getId()));
        doctors.add(newDoctor);
    }

    public List<Doctor> searchByPhone(String phone) {
        return doctors.stream()
                .filter(d -> d.getPhone().contains(phone))
                .toList();
    }
}