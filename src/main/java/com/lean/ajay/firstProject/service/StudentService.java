package com.lean.ajay.firstProject.service;

import com.lean.ajay.firstProject.dto.AddStudentRequestDto;
import com.lean.ajay.firstProject.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    StudentDto getStudentById(Long id);

    List<StudentDto> getAllStudents();

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudent(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
