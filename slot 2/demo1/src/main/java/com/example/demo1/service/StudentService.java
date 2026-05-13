package com.example.demo1.service;

import com.example.demo1.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void createStudent(String name, String email, int age) {
        Student s = new Student(name, email, age);
        em.persist(s); // Lệnh INSERT
        System.out.println("Saved with ID = " + s.getId());
    }

    @Transactional(readOnly = true)
    public void printAll() {
        TypedQuery<Student> query = em.createQuery("SELECT s FROM Student s", Student.class);
        List<Student> students = query.getResultList();
        students.forEach(System.out::println);
    }

    @Transactional
    public void updateStudent(Long id, String newName, String newEmail, int newAge) {
        // Bước 1: Tìm sinh viên theo ID
        Student student = em.find(Student.class, id);

        if (student != null) {
            // Bước 2: Cập nhật thông tin bằng các hàm Setter
            // Nhờ có @Transactional, JPA sẽ tự động theo dõi và sinh ra lệnh UPDATE
            // vào Database khi hàm này kết thúc mà không cần gọi hàm lưu nào khác.
            student.setFullName(newName);
            student.setEmail(newEmail);
            student.setAge(newAge);
            System.out.println("Đã cập nhật thành công sinh viên có ID = " + id);
        } else {
            System.out.println("Không tìm thấy sinh viên với ID = " + id + " để cập nhật.");
        }
    }

    @Transactional
    public void deleteStudent(Long id) {
        // Bước 1: Tìm sinh viên cần xóa
        Student student = em.find(Student.class, id);

        if (student != null) {
            // Bước 2: Xóa thực thể khỏi Database bằng hàm remove()
            em.remove(student);
            System.out.println("Đã xóa thành công sinh viên có ID = " + id);
        } else {
            System.out.println("Không tìm thấy sinh viên với ID = " + id + " để xóa.");
        }
    }
}