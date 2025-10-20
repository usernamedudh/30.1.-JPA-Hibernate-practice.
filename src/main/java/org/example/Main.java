package com.example;

import com.example.dao.StudentDaoImpl;
import com.example.model.Student;
import com.example.model.Homework;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentDaoImpl dao = new StudentDaoImpl();

        Student s = new Student();
        s.setFirstName("Ivan");
        s.setLastName("Petrov");
        s.setEmail("ivan.petrov@example.com");

        Homework hw = new Homework();
        hw.setDescription("Hibernate practice");
        hw.setDeadline(LocalDate.now().plusDays(7));
        hw.setMark(0);

        s.addHomework(hw);

        dao.save(s);

        Student byEmail = dao.findByEmail("ivan.petrov@example.com");
        System.out.println("Found by email: " + byEmail);

        List<Student> all = dao.findAll();
        System.out.println("All students count: " + all.size());

        if (byEmail != null) {
            byEmail.setLastName("Updated");
            dao.update(byEmail);
            System.out.println("After update: " + dao.findById(byEmail.getId()));

           // boolean deleted = dao.deleteById(byEmail.getId());
            // System.out.println("Deleted: " + deleted);
        }

        System.exit(0);
    }
}
