package controller;

import model.student;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import servise.studentServise;

import java.util.List;

@Controller
public class studentController {
    private studentServise studentServise;
    public studentController(studentServise studentServise) {
        this.studentServise = studentServise;
    }
    @PostMapping("/create-post")
    public ResponseEntity<String> createStudents(@RequestBody  student student) {
        student saved = studentServise.createStudent(student);
        return ResponseEntity.ok("ok");
    }
    @GetMapping("/get-student")
    public List<student> getAll() {
        return studentServise.getStudents();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        studentServise.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update-student")
    public ResponseEntity<String> updateStudent(@RequestBody student student, @RequestBody Long id ) {
       studentServise.updateStudent(student,id);
       return ResponseEntity.ok("ok");


    }




}
