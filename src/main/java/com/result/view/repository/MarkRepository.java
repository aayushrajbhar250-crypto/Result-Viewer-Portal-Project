package com.result.view.repository;

import com.result.view.entity.Mark;
import com.result.view.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MarkRepository extends JpaRepository<Mark,Long> {

    List<Mark> findByStudent(Student student);
}
