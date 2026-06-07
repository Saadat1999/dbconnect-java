package com.bootcamp.dbconnect.repository;

import com.bootcamp.dbconnect.model.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    Optional<StudentEntity> findStudentEntityById(Integer integer);
}
