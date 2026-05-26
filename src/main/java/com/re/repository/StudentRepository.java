package com.re.repository;

import com.re.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students;

    public StudentRepository() {
        students = new ArrayList<>();

        students.add(new Student("SV001", "Nguyễn Văn A", 8.9));
        students.add(new Student("SV002", "Trần Thị Nở", 9.9));
        students.add(new Student("SV003", "Lê Văn Tèo", 3.9));
    }

    public List<Student> findAll(){
        return students;
    }
}
