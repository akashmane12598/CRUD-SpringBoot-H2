package com.example.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.CreateStudentRequest;
import com.example.dto.StudentResponse;
import com.example.dto.TeacherResponse;
import com.example.dto.UpdateStudentRequest;
import com.example.entity.Student;
import com.example.entity.Teacher;
import com.example.repository.StudentRepository;
import com.example.repository.StudentTeacherRepository;

@Service
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentTeacherRepository studentTeacherRepository;

    public StudentService(
            StudentRepository studentRepository,
            StudentTeacherRepository studentTeacherRepository) {
        this.studentRepository = studentRepository;
        this.studentTeacherRepository = studentTeacherRepository;
    }
    public StudentResponse createStudent(CreateStudentRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Student email already exists");
        }

        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());

        Student savedStudent = studentRepository.save(student);
        return toStudentResponse(savedStudent);
    }
    
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::toStudentResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        Student student = findStudentOrThrow(id);
        return toStudentResponse(student);
    }
    
    public StudentResponse updateStudent(Long id, UpdateStudentRequest request) {
        Student student = findStudentOrThrow(id);

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());

        return toStudentResponse(student);
    }

    public void deleteStudent(Long id) {
        Student student = findStudentOrThrow(id);
        studentRepository.delete(student);
    }

    @Transactional(readOnly = true)
    public List<TeacherResponse> getTeachersByStudentId(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new NoSuchElementException("Student not found with id: " + studentId);
        }

        return studentTeacherRepository.findTeachersByStudentId(studentId)
                .stream()
                .map(this::toTeacherResponse)
                .toList();
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + id));
    }
    
    private StudentResponse toStudentResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }

    private TeacherResponse toTeacherResponse(Teacher teacher) {
        return new TeacherResponse(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getEmail(),
                teacher.getSubject()
        );
    }
    
}
