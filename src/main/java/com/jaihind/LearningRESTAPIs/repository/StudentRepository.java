package com.jaihind.LearningRESTAPIs.repository;

import com.jaihind.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository  extends JpaRepository<Student,Long> {
}
