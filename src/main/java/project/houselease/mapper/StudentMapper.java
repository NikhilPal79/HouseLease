package project.houselease.mapper;

import project.houselease.dto.StudentDto;
import project.houselease.entity.Student;

public class StudentMapper {


    /// converting jpa into entity

    public static Student mapToStudent(StudentDto studentDto) {
        Student student = new Student(studentDto.getId(),
                studentDto.getName(),
                studentDto.getSurname(),
                studentDto.getJob()
        );
        return student;
    }

    /// converting entity into jpa

    public static StudentDto mamToStudentDto(Student student) {
        StudentDto studentDto = new StudentDto(
                student.getId(),
                student.getName(),
                student.getSurname(),
                student.getJob()
        );
        return studentDto;
    }


}
