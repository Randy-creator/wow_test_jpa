package org.personnal.databaselearning.service;

import org.personnal.databaselearning.models.Student;
import org.personnal.databaselearning.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
  private final StudentRepository studentRepository;

  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  public Student saveStudent(Student student) {
    return studentRepository.save(student);
  }
}
