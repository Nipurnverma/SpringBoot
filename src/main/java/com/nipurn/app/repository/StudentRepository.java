package com.nipurn.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nipurn.app.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
