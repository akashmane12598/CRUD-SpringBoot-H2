package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.StudentTeacher;
import com.example.entity.Teacher;

public interface StudentTeacherRepository extends JpaRepository<StudentTeacher, Long> {

    @Query("""
        SELECT st.teacher
        FROM StudentTeacher st
        WHERE st.student.id = :studentId
    """)
    List<Teacher> findTeachersByStudentId(Long studentId);
}
