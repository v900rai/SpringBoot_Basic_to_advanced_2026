package com.vishal.studentapp.service;


import com.vishal.studentapp.entity.Student;
import com.vishal.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    public class StudentService {

        @Autowired
        private StudentRepository repository;

        public List<Student> getAllStudents() {
            return repository.findAll();
        }

        public Student getStudentById(int id) {
            return repository.findById(id).orElse(null);
        }

        public Student saveStudent(Student student) {
            return repository.save(student);
        }

        public Student updateStudent(Student student) {
            return repository.save(student);
        }

        public void deleteStudent(int id) {
            repository.deleteById(id);
        }
    }


