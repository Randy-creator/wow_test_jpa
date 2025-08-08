package org.personnal.databaselearning.endpoint;

import org.personnal.databaselearning.models.Student;
import org.personnal.databaselearning.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @GetMapping
  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }

  @PostMapping
  public Student createStudents(@RequestBody Student student) {
    return studentService.saveStudent(student);
  }
}
