package project.houselease.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.houselease.dto.StudentDto;
import project.houselease.entity.Student;
import project.houselease.mapper.StudentMapper;
import project.houselease.repo.StudentRepo;
import project.houselease.service.StudentService;
@Service
public class StudentServiceImp implements StudentService {

    ///
    private StudentRepo studentRepo;

    @Autowired
    public StudentServiceImp(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    ///  1st method = createAccount

    @Override
    public StudentDto createStudent(StudentDto studentDto) {       /// input StudentDto object which is studentDto
        Student student = StudentMapper.mapToStudent(studentDto);  /// converting DTO INTO ENTITY studentDto
        Student saved = studentRepo.save(student);                 /// SAVING ENTITY INTO REPO BCZ REPO DONT WORK WITH DTO
        return StudentMapper.mamToStudentDto(saved);               /// CONVERTING ENTITY INTO DTO BCZ ENTITY SHOULD NOT BE EXPOSED TO API

    }

    ///  2nd method

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        return StudentMapper.mamToStudentDto(student);

    }

    @Override
    public StudentDto deleteStudentById(Long id) {
        Student student =  studentRepo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        /// cannot delete the student directly, have to find the student then you delete it
        studentRepo.deleteById(id);
        return StudentMapper.mamToStudentDto(student);
    }
}
