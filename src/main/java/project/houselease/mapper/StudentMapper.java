package project.houselease.mapper;

import project.houselease.dto.StudentDto;
import project.houselease.entity.Student;

public class StudentMapper {


    /// converting dto into entity

    public static Student maptoStudent(StudentDto studentDto) {
        Student student = new Student(
                studentDto.getId(),
                studentDto.getName(),
                studentDto.getSurname(),
                studentDto.getJob()
        );
        return student;
    }

    /// converting entity into dto

    public static StudentDto maptoStudentDto(Student student) {
        StudentDto studentDto = new StudentDto(student.getId(),
                student.getName(),
                student.getSurname(),
                student.getJob()
        );
        return studentDto;
    }

}
