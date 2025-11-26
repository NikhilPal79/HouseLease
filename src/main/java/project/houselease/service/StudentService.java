package project.houselease.service;

import project.houselease.dto.StudentDto;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);

    StudentDto getStudentById(Long id);

    StudentDto deleteStudentById(Long id);



}
