package com.vishal.studentapp.Controller;
import com.vishal.studentapp.entity.Student;
import com.vishal.studentapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
    public class HelloController {
/*
        @RestController
        @RequestMapping("/api")
        public class StudentController{
            @GetMapping("/student")
            public Map<String, String> getStudent() {
                Map<String, String> data = new HashMap<>();
                data.put("name", "Vishal");
                data.put("course", "Java");
                data.put("id","one");
                return data;
            }
        }*/


    @RestController
    @RequestMapping("/students")
    public class StudentController {

        @Autowired
        private StudentService service;

        // GET all students
        @GetMapping
        public List<Student> getAllStudents() {
            return service.getAllStudents();
        }

        // GET student by id
        @GetMapping("/{id}")
        public Student getStudent(@PathVariable int id) {
            return service.getStudentById(id);
        }

        // POST - add student
        @PostMapping
        public Student addStudent(@RequestBody Student student) {
            return service.saveStudent(student);
        }

        // PUT - update student
        @PutMapping("/{id}")
        public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
            student.setId(id);
            return service.updateStudent(student);
        }

        // DELETE student
        @DeleteMapping("/{id}")
        public String deleteStudent(@PathVariable int id) {
            service.deleteStudent(id);
            return "Student deleted successfully";
        }
    }

}



