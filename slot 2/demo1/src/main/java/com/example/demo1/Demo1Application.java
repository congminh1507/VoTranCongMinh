package com.example.demo1;

import com.example.demo1.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Demo1Application {

    public static void main(String[] args) {
        // Khởi chạy ứng dụng Spring Boot
        SpringApplication.run(Demo1Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(StudentService service) {
        return args -> {
            System.out.println("--- ĐANG THÊM DỮ LIỆU SINH VIÊN ---");
            service.createStudent("Nguyễn Văn A", "a@fpt.edu.vn", 20);
            service.createStudent("Trần Thị B", "b@fpt.edu.vn", 21);

            System.out.println("\n--- DANH SÁCH BAN ĐẦU ---");
            service.printAll();

            System.out.println("\n--- ĐANG CẬP NHẬT SINH VIÊN ID = 1 ---");
            // Đổi tên sinh viên A thành A Plus, tuổi 22
            service.updateStudent(1L, "Nguyễn Văn A Plus", "aplus@fpt.edu.vn", 22);

            System.out.println("\n--- ĐANG XÓA SINH VIÊN ID = 2 ---");
            service.deleteStudent(2L);

            System.out.println("\n--- DANH SÁCH SAU KHI SỬA VÀ XÓA ---");
            service.printAll();
        };
    }
}