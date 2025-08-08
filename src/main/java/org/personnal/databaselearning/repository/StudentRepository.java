package org.personnal.databaselearning.repository;

import org.personnal.databaselearning.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
  Student findByEmail(String email);
}
