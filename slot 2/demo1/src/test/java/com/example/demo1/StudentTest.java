package com.example.demo1;

import com.example.demo1.entity.Student;
import com.example.demo1.service.StudentService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class StudentTest {

    @Autowired
    private StudentService studentService;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void testCreateAndRetrieveStudentFromDatabase() {
        // Tạo student mới
        studentService.createStudent("Test Student", "test@fpt.edu.vn", 25);
        entityManager.flush();
        entityManager.clear();

        // Lấy student với ID = 3 từ database
        // (ID = 3 vì CommandLineRunner đã tạo ID 1 và 2 lúc app khởi động)
        Student retrievedStudent = entityManager.find(Student.class, 3L);

        assertNotNull(retrievedStudent, "Student should exist in database");
        assertEquals(3L, retrievedStudent.getId());
        assertEquals("Test Student", retrievedStudent.getFullName());
        assertEquals("test@fpt.edu.vn", retrievedStudent.getEmail());
        assertEquals(25, retrievedStudent.getAge());
    }

    // 2. Bài test XÓA
    @Test
    public void testDeleteStudent() {
        // Tạo một sinh viên (ID sẽ là 3)
        studentService.createStudent("Sinh Viên Xóa", "xoa@fpt.edu.vn", 22);
        entityManager.flush();
        entityManager.clear();

        // Gọi hàm xóa
        studentService.deleteStudent(3L);
        entityManager.flush();
        entityManager.clear();

        // Tìm lại xem còn không (kỳ vọng là null)
        Student deletedStudent = entityManager.find(Student.class, 3L);
        assertNull(deletedStudent, "Sinh viên phải là null vì đã bị xóa");
    }
}